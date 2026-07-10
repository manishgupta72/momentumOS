package com.manish.momentumOS.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {

        @GetMapping("/health-check")
        public String healthCheck(){
        return "All Ok from momentum_os!";
    }
}
