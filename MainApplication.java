package com.cvr.spas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.security.SecureRandom;
import java.util.*;

@SpringBootApplication
@Controller
public class MainApplication {

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    // ===== Registration Page =====
    @GetMapping("/register")
    public String registerPage() {
        return "register"; // loads register.html
    }

    // ===== Handle Registration =====
    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String email,
                           @RequestParam String password,
                           Model model) {
        List<String> errors = validatePolicy(username, password);
        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            return "register";
        }
        String hashed = new BCryptPasswordEncoder(12).encode(password);
        model.addAttribute("message", "Password accepted. OTP sent to email (demo shows here).");
        model.addAttribute("otp", generateOTP());
        return "otp";
    }

    // ===== OTP Page =====
    @GetMapping("/otp")
    public String otpPage() {
        return "otp";
    }

    // ===== Login Page =====
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ===== Password Policy =====
    private List<String> validatePolicy(String username, String password) {
        List<String> errors = new ArrayList<>();
        if (password.length() < 12) errors.add("Password must be at least 12 characters.");
        if (!password.matches(".*[A-Z].*")) errors.add("Must contain uppercase.");
        if (!password.matches(".*[a-z].*")) errors.add("Must contain lowercase.");
        if (!password.matches(".*[0-9].*")) errors.add("Must contain digit.");
        if (!password.matches(".*[^a-zA-Z0-9].*")) errors.add("Must contain special character.");
        if (password.matches(".*(.)\\1{2,}.*")) errors.add("No 3+ consecutive repeats.");
        if (password.toLowerCase().contains(username.toLowerCase())) errors.add("Cannot contain username.");
        return errors;
    }

    // ===== OTP Generator =====
    private String generateOTP() {
        SecureRandom random = new SecureRandom();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }
}
