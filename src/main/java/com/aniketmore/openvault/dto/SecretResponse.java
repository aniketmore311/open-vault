package com.aniketmore.openvault.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SecretResponse {
    private Long id;
    private String name;
    private String value;
    
    public SecretResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public SecretResponse(Long id, String name, String value) {
        this.id = id;
        this.name = name;
        this.value = value;
    }
}