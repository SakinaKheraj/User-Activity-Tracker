package org.example.controller;

import org.example.model.UserActivityEvent;
import org.example.service.ProducerService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class ProducerController {

    private final ProducerService producerService;
    
    @PostMapping("/track")
    public String trackEvent(@RequestBody UserActivityEvent event) {
        //TODO: process POST request
        producerService.publishEvent(event);
        return "Event Published";
    }
    
}
