package com.kartik.Multi_user.controller;



import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatControllerWeb {

    @GetMapping("/")
    public String index() {
        return "chat"; // Thymeleaf template
    }
}
