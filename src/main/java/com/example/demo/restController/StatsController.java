package com.example.demo.restController;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.VisitCounterService;

@RestController
public class StatsController {

    @Autowired
    private VisitCounterService visitCounterService;

    @GetMapping("/page-visits")
    public Map<String, Long> getPageVisits() {
        return visitCounterService.getAllCounts();
    }
}

