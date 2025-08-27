package org.saida.feedbackanalyzer.security.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordGenerator implements CommandLineRunner {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        String rawPassword = "user";
        String encodedPassword = passwordEncoder.encode(rawPassword);
        System.out.println("Mot de passe encodé : " + encodedPassword);
    }
}
