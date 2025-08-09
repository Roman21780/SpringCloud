package ru.netology.configclient.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigController {

    @Value("${message}")
    private String message;

    @Value("${profile-specific}")
    private String profileSpecific;

    @Value("${app.mee}")
    private String appName;

    @GetMapping("/message")
    public String getMessage() {
        return message;
    }

    @GetMapping("/profile")
    public String getProfileSpecific() {
        return profileSpecific;
    }

    @GetMapping("/app-name")
    public String getAppName() {
        return appName;
    }
}
