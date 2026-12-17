package com.example.marketplace.controller;
import com.example.marketplace.model.User;
import com.example.marketplace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session) {

        User user = userRepository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {

            session.setAttribute("user", user);

            if (user.getAdmin()) {
                return "redirect:/admin";
            } else {
                return "redirect:/home";
            }
        }
        return "login";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String confirm_password,
                           @RequestParam(defaultValue = "false") boolean admin) {
        if (!password.equals(confirm_password)) {
            return "register"; // passwords don't match
        }
        if (userRepository.findByUsername(username) != null) {
            return "register"; // username already exists
        }

        User user = new User(username, password, admin);
        userRepository.save(user);

        return "login";
    }
}