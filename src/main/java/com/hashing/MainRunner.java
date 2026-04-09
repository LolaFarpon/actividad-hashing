package com.hashing;

import com.hashing.service.HashService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MainRunner {

    @Bean
    CommandLineRunner run() {
        return args -> {

            HashService service = new HashService();
            String password = "utn_2026";

            System.out.println("===== MD5 =====");
            System.out.println(service.hashMD5(password));
            System.out.println(service.hashMD5(password));

            System.out.println("\n===== BCrypt =====");
            System.out.println("Rounds 4: " + service.hashBCrypt(password, 4));
            System.out.println("Rounds 10: " + service.hashBCrypt(password, 10));
            System.out.println("Rounds 15: " + service.hashBCrypt(password, 15));

            System.out.println("\n===== Argon2 =====");
            System.out.println(service.hashArgon2(password));

            System.out.println("\n===== SALT + PEPPER =====");
            String salt = service.generarSalt();
            String hashFinal = service.hashConSaltYPepper(password, salt);

            System.out.println("Salt: " + salt);
            System.out.println("Hash final: " + hashFinal);
        };
    }
}
