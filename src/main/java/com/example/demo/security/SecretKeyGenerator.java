package com.example.demo.security;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.util.Base64;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class SecretKeyGenerator {
    public static void main(String[] args) {
        byte[] key = Keys.secretKeyFor(SignatureAlgorithm.HS512).getEncoded();
        String base64Key = Base64.getEncoder().encodeToString(key);
        System.out.println("YOUR BASE64 SECRET:");
        System.out.println(base64Key);
        
        // ✅ Encode to base64url
        String base64urlKey = Base64.getUrlEncoder().withoutPadding().encodeToString(key);
        System.out.println("✅ BASE64URL (use for jwt.io):");
        System.out.println(base64urlKey);
        
        Instant now = Instant.now();
        ZonedDateTime utcTime = now.atZone(ZoneOffset.UTC);
        System.out.println("Current UTC time: " + utcTime);
    }
    
    
}

