package com.desarrollo.complexivo_taller_app.controllers;

import com.desarrollo.complexivo_taller_app.models.User;
import com.desarrollo.complexivo_taller_app.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    UserService userService;

    @GetMapping("/login")
    public String login(){
        return "auth/login";
    }

    @GetMapping("/register")
    public String register(Model model){
        model.addAttribute("user", new User());
        return "auth/register";
    }

    @PostMapping("/register")
    public String saveUser(@ModelAttribute User user){
        userService.save(user);
        return "redirect:/login";
    }
}