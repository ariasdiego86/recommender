package com.project.recommender.web.controller;

import com.project.recommender.domain.service.RecommenderAiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final RecommenderAiService aiService;

    private final String platform;

    //${spring.application.name} es "recommender" (hay que darle clic al nombre para ver el valor)
    public HelloController(RecommenderAiService aiService, @Value("${spring.application.name}") String platform)
    {
        this.aiService = aiService;
        this.platform = platform;
    }

    @GetMapping("/hello")
    public String hello ()
    {
        //Agarra el valor de spring.application.name
        return this.aiService.generateGreeting(this.platform);
    }
}
