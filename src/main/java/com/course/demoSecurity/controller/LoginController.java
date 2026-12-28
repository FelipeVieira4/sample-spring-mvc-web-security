package com.course.demoSecurity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/showMyLoginPage")
    public String getLoginPage() {
        return "fancy-login";
    }

    @GetMapping("/acess-danied")
    public String showAccessDenied() {

        return "acess-danied";
    }
}
