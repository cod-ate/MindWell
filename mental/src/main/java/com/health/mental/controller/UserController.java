package com.health.mental.controller;

import com.health.mental.entity.User;
import com.health.mental.services.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController
{
    @Autowired
    private UserService us;

    @GetMapping("/regPage")
    public String regUser(Model model)
    {
        model.addAttribute("user", new User());
        return "register";
    }
    @PostMapping("/regForm")
    public String fillRegForm(@ModelAttribute("user") User user, Model model)
    {
        boolean status= us.addUser(user);
        if(status)
            return "login";
        model.addAttribute("error","Registration failed");
        return "register";
    }

    @GetMapping("/loginPage")
    public String loginUser(Model model)
    {
        model.addAttribute("user", new User());
        return "login";
    }
    @PostMapping("/loginForm")
    public String fillLoginForm(@ModelAttribute("user") User user, Model model, HttpSession session)
    {
        User validUser= us.checkUser(user.getEmail(), user.getPassword());
        if(validUser!=null)
        {
            session.setAttribute("sessionUserObj",validUser);
            return "redirect:/dashPage";
        }
        model.addAttribute("error","Login failed");
        return "login";
    }
}
