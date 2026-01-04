package com.RiskScoring.FraudDetection.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FraudController {

    @GetMapping(path="/health")
    public String controller(){
        return "Application is Running!";
    }
}
