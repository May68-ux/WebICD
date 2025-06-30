package com.example.demo.services;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service("visitCounterService")
public class VisitCounterService {
    private final ConcurrentHashMap<String, AtomicLong> pageVisits = new ConcurrentHashMap<>();

    public long incrementAndGet(String pageUrl) {
        return pageVisits
            .computeIfAbsent(pageUrl, k -> new AtomicLong(0))
            .incrementAndGet();
    }

    public long getVisitCount(String pageUrl) {
        return pageVisits.getOrDefault(pageUrl, new AtomicLong(0)).get();
    }

    public Map<String, Long> getAllCounts() {
        return pageVisits.entrySet()
                         .stream()
                         .collect(Collectors.toMap(
                             Map.Entry::getKey,
                             e -> e.getValue().get()
                         ));
    }
    
    public long getTotalVisitCount() {
        return pageVisits.values().stream()
                         .mapToLong(AtomicLong::get)
                         .sum();
    }

}

