package com.exam.onlineexam.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // returns login.html
    }

    @GetMapping("/user-dashboard")  // changed from /dashboard
    public String dashboardPage() {
        return "dashboard";
    }

}
