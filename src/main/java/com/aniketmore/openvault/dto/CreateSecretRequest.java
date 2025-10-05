package com.aniketmore.openvault.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateSecretRequest {
    
    @NotBlank(message = "Secret name is required")
    private String name;
    
    @NotBlank(message = "Secret value is required")
    private String value;
}