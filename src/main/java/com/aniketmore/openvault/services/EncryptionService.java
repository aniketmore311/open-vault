package com.aniketmore.openvault.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Service
public class EncryptionService {
    
    private static final String AES_ALGORITHM = "AES";
    private static final String AES_TRANSFORMATION = "AES/ECB/PKCS5Padding";
    
    @Value("${openvault.encryption.kek}")
    private String kekBase64;
    
    /**
     * Gets the KEK (Key Encryption Key) from application properties
     */
    public SecretKey getKEK() {
        if (kekBase64 == null || kekBase64.isEmpty()) {
            throw new RuntimeException("KEK not configured. Please set 'openvault.encryption.kek' property");
        }
        
        try {
            byte[] kekBytes = Base64.getDecoder().decode(kekBase64);
            return new SecretKeySpec(kekBytes, AES_ALGORITHM);
        } catch (Exception e) {
            throw new RuntimeException("Invalid KEK format", e);
        }
    }
    
    /**
     * Generates a new DEK (Data Encryption Key)
     */
    public SecretKey generateDEK() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(AES_ALGORITHM);
            keyGenerator.init(256);
            return keyGenerator.generateKey();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate DEK", e);
        }
    }
    
    /**
     * Encrypts the DEK with the KEK
     */
    public byte[] encryptDEK(SecretKey dek, SecretKey kek) {
        try {
            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, kek);
            return cipher.doFinal(dek.getEncoded());
        } catch (Exception e) {
            throw new RuntimeException("Failed to encrypt DEK", e);
        }
    }
    
    /**
     * Decrypts the DEK using the KEK
     */
    public SecretKey decryptDEK(byte[] encryptedDek, SecretKey kek) {
        try {
            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, kek);
            byte[] decryptedDek = cipher.doFinal(encryptedDek);
            return new SecretKeySpec(decryptedDek, AES_ALGORITHM);
        } catch (Exception e) {
            throw new RuntimeException("Failed to decrypt DEK", e);
        }
    }
    
    /**
     * Encrypts the secret value with the DEK
     */
    public byte[] encryptSecret(String secretValue, SecretKey dek) {
        try {
            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, dek);
            return cipher.doFinal(secretValue.getBytes());
        } catch (Exception e) {
            throw new RuntimeException("Failed to encrypt secret", e);
        }
    }
    
    /**
     * Decrypts the secret value with the DEK
     */
    public String decryptSecret(byte[] encryptedSecret, SecretKey dek) {
        try {
            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, dek);
            byte[] decryptedSecret = cipher.doFinal(encryptedSecret);
            return new String(decryptedSecret);
        } catch (Exception e) {
            throw new RuntimeException("Failed to decrypt secret", e);
        }
    }
}