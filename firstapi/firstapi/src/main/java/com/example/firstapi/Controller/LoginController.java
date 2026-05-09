package com.example.firstapi.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @GetMapping("/login")
    public String login(){
        return "login completed";
    }

    @GetMapping("/logout")
    public String logout(){
        return "logout completed";
    }
}
