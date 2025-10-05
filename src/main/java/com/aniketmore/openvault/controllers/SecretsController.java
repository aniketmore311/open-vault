package com.aniketmore.openvault.controllers;

import com.aniketmore.openvault.dto.CreateSecretRequest;
import com.aniketmore.openvault.dto.SecretResponse;
import com.aniketmore.openvault.services.SecretService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/secrets")
public class SecretsController {
    
    @Autowired
    private SecretService secretService;
    
    @PostMapping
    public ResponseEntity<SecretResponse> createSecret(@Valid @RequestBody CreateSecretRequest request) {
        System.out.println("Received create secret request: " + request);
        try {
            // Validate input
            if (request.getName() == null || request.getName().trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            
            if (request.getValue() == null || request.getValue().trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            
            SecretResponse response = secretService.createSecret(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<SecretResponse> getSecret(@PathVariable Long id) {
        try {
            SecretResponse secretResponse = secretService.getSecret(id);
            return ResponseEntity.ok(secretResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
