package com.hashing.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class HashService {

    private static final String PEPPER = "pepper_secreto";

   
    public String hashMD5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(input.getBytes());

            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    
    public String hashBCrypt(String input, int rounds) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(rounds);
        return encoder.encode(input);
    }

    
    public String hashArgon2(String input) {
        Argon2PasswordEncoder encoder = new Argon2PasswordEncoder(
        16,  
        32,   
        1,    
        65536, // memoria (64 MB)
        3     
        );
        return encoder.encode(input);
    }

   
    public String generarSalt() {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return bytesToHex(salt);
    }

    public String hashConSaltYPepper(String password, String salt) {
        String combinado = password + salt + PEPPER;
        return hashMD5(combinado);
    }

   
    private String bytesToHex(byte[] bytes) {
        StringBuilder hex = new StringBuilder();
        for (byte b : bytes) {
            hex.append(String.format("%02x", b));
        }
        return hex.toString();
    }
}