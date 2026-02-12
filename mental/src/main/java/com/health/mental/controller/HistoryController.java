package com.health.mental.controller;

import com.health.mental.entity.AiReflection;
import com.health.mental.entity.User;
import com.health.mental.services.AiReflectionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
public class HistoryController
{
    @Autowired
    private AiReflectionService ars;
    @GetMapping("/historyPage")
    public String getHistoryPage(Model model, HttpSession session)
    {
        User user= (User)session.getAttribute("sessionUserObj");
        if(user==null)
            return "redirect:/loginPage";
        List<AiReflection> history= ars.getLast10ForUser(user.getEmail());

        if(history==null)
            history= new ArrayList<>();
        model.addAttribute("historyIs",history);
        return "history";
    }
}
