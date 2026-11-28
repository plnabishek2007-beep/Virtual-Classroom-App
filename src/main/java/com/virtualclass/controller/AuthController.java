package com.virtualclass.controller;

import com.virtualclass.entity.*;
import com.virtualclass.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller @RequiredArgsConstructor
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    @GetMapping("/") public String home() { return "redirect:/dashboard"; }
    @GetMapping("/login") public String login() { return "auth/login"; }
    @GetMapping("/register") public String register(Model model) {
        model.addAttribute("user",new User()); return "auth/register";
    }
    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {
        if(users.findByEmail(user.getEmail()).isPresent()) {
            model.addAttribute("error","An account already exists for this email.");
            model.addAttribute("user",user); return "auth/register";
        }
        if(user.getRole()==null) user.setRole(Role.STUDENT);
        if(user.getRole()==Role.ADMIN) user.setRole(Role.STUDENT);
        user.setPassword(encoder.encode(user.getPassword())); users.save(user);
        return "redirect:/login?registered";
    }
    @GetMapping("/403") public String denied(){ return "error/403"; }
}
