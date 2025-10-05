package com.aniketmore.openvault.controllers;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class HealthCheckController {
    @GetMapping("/healthz")
    public Map<String, String> healthCheck() {
        return Map.of("status", "healthy");
    }

}
