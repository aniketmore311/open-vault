package com.aniketmore.openvault.utils;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class KEKGenerator {
    
    public static void main(String[] args) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(256);
            SecretKey kek = keyGenerator.generateKey();
            
            String kekBase64 = Base64.getEncoder().encodeToString(kek.getEncoded());
            
            System.out.println("Generated KEK (copy this to your KEK environment variable):");
            System.out.println(kekBase64);
            System.out.println();
            System.out.println("Set environment variable like this:");
            System.out.println("export KEK=" + kekBase64);
            System.out.println("or on Windows:");
            System.out.println("set KEK=" + kekBase64);
            
        } catch (Exception e) {
            System.err.println("Failed to generate KEK: " + e.getMessage());
            e.printStackTrace();
        }
    }
}