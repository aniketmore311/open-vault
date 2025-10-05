package com.aniketmore.openvault.services;

import com.aniketmore.openvault.dto.CreateSecretRequest;
import com.aniketmore.openvault.dto.SecretResponse;
import com.aniketmore.openvault.models.Secret;
import com.aniketmore.openvault.repositories.SecretRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKey;

@Service
@Transactional
public class SecretService {
    
    @Autowired
    private SecretRepository secretRepository;
    
    @Autowired
    private EncryptionService encryptionService;
    
    public SecretResponse createSecret(CreateSecretRequest request) {
        try {
            SecretKey kek = encryptionService.getKEK();
            
            SecretKey dek = encryptionService.generateDEK();
            
            byte[] encryptedDek = encryptionService.encryptDEK(dek, kek);
            
            byte[] encryptedValue = encryptionService.encryptSecret(request.getValue(), dek);
            
            Secret secret = new Secret();
            secret.setName(request.getName());
            secret.setDek(encryptedDek);
            secret.setValue(encryptedValue);
            
            Secret savedSecret = secretRepository.save(secret);
            
            return new SecretResponse(savedSecret.getId(), savedSecret.getName());
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to create secret: " + e.getMessage(), e);
        }
    }
    
    public SecretResponse getSecret(Long secretId) {
        try {
            Secret secret = secretRepository.findById(secretId)
                .orElseThrow(() -> new RuntimeException("Secret not found"));
            
            SecretKey kek = encryptionService.getKEK();
            
            SecretKey dek = encryptionService.decryptDEK(secret.getDek(), kek);
            
            String decryptedValue = encryptionService.decryptSecret(secret.getValue(), dek);
            
            return new SecretResponse(secret.getId(), secret.getName(), decryptedValue);
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve secret: " + e.getMessage(), e);
        }
    }
}