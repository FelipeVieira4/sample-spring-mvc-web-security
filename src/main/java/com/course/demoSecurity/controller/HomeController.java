package com.course.demoSecurity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String showHome() {
        return "home";
    }

    @GetMapping("/leaders")
    public String showLeaderPage() {
        return "leader-page";
    }

    @GetMapping("/systems")
    public String showSystemPage() {
        return "system-page";
    }
}
