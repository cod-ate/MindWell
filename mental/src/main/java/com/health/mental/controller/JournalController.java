package com.health.mental.controller;

import com.health.mental.entity.AiReflection;
import com.health.mental.entity.JournalEntries;
import com.health.mental.entity.User;
import com.health.mental.services.AiReflectionService;
import com.health.mental.services.JournalService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class JournalController
{
    @Autowired
    private JournalService js;
    @Autowired
    private AiReflectionService ars;

    @GetMapping("/dashPage")
    public String getDashPage(Model model, HttpSession session)
    {
        User user= (User)session.getAttribute("sessionUserObj");
        if(user==null)
            return "redirect:/loginPage";

        List<AiReflection> recent2= ars.getLast2ForUser(user.getEmail());
        if(recent2==null)
            recent2= new ArrayList<>();
        model.addAttribute("userName",user.getName().toUpperCase());
        model.addAttribute("recentIs",recent2);

        List<String> emotionsList= ars.getEmotionsList(user.getEmail());
        String mostFrequentEmotion= calculateAverageEmotion(emotionsList);
        model.addAttribute("avgMood",mostFrequentEmotion);

        model.addAttribute("journalEntry", new JournalEntries());
        return "dashboard";
    }
    @PostMapping("/dashForm")
    public String fillDashForm(@ModelAttribute("journalEntry") JournalEntries journalEntry, Model model, HttpSession session)
    {
        User user= (User) session.getAttribute("sessionUserObj");
        if(user==null)
        {
            return "redirect:/loginPage";
        }
        String userId= user.getEmail();
        journalEntry.setUid(userId);
        js.addContent(journalEntry);

        model.addAttribute("userName",user.getName().toUpperCase());

        AiReflection ar= sendMessage(journalEntry.getContent());
        ar.setUserId(user.getEmail());
        ars.addDetails(ar);

        List<String> emotionsList= ars.getEmotionsList(user.getEmail());
        String mostFrequentEmotion= calculateAverageEmotion(emotionsList);
        model.addAttribute("avgMood",mostFrequentEmotion);

        List<AiReflection> recent2= ars.getLast2ForUser(user.getEmail());
        if(recent2==null)
            recent2= new ArrayList<>();
        model.addAttribute("recentIs",recent2);

        model.addAttribute("reflectedDetails", ar);
        model.addAttribute("journalEntry", new JournalEntries());
        return "dashboard";
    }


    public AiReflection sendMessage(String message) {

        String pythonUrl = "http://localhost:5000/receive_message";

        RestTemplate restTemplate = new RestTemplate();

        Map<String, String> jsonData = new HashMap<>();
        jsonData.put("message", message);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> request =
                new HttpEntity<>(jsonData, headers);

        return restTemplate.postForObject(
                pythonUrl,
                request,
                AiReflection.class
        );
    }

    public String calculateAverageEmotion(List<String> emotions)
    {
        if (emotions == null || emotions.isEmpty())
            return "";

        Map<String, Integer> countMap = new HashMap<>();
        for (String emotion : emotions)
            countMap.put(emotion, countMap.getOrDefault(emotion, 0) + 1);

        String mostFrequent = null;
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : countMap.entrySet())
            if (entry.getValue() > maxCount)
            {
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        return mostFrequent;
    }

    @GetMapping("/logout")
    public String logout(HttpSession session)
    {
        session.invalidate();
        return "redirect:/loginPage";
    }
}