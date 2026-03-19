package com.smart.Controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.smart.dao.UserRepository;
import com.smart.entities.User;

@Controller
public class HomeController {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    // Home Page
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Home - Smart Contact Manager");
        return "home";
    }

    // About Page
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About - Smart Contact Manager");
        return "about";
    }

    // Signup Page
    @GetMapping("/signup")
    public String signup(Model model) {
        model.addAttribute("title", "Signup - Smart Contact Manager");
        model.addAttribute("user", new User());
        return "signup";
    }

    // Register User
    @PostMapping("/do_register")
    public String registerUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult result,
            @RequestParam(value = "agreement", defaultValue = "false") boolean agreement,
            Model model) {

        try {

            // validation error
            if (result.hasErrors()) {
                model.addAttribute("user", user);
                return "signup";
            }

            // terms and condition check
            if (!agreement) {
                model.addAttribute("message", "Please accept Terms and Conditions!");
                return "signup";
            }

            // encrypt password
            user.setPassword(passwordEncoder.encode(user.getPassword()));

            // default values
            user.setRole("ROLE_USER");
            user.setEnabled(true);
            user.setImageUrl("default.png");

            // save user
            userRepository.save(user);

            model.addAttribute("message", "Successfully Registered!");
            model.addAttribute("user", new User());

        } catch (Exception e) {

            e.printStackTrace();
            model.addAttribute("message", "Something went wrong! " + e.getMessage());
            model.addAttribute("user", user);
        }

        return "signup";
    }

    // Custom Login Page
    @GetMapping("/login")
    public String customLogin(Model model) {

        model.addAttribute("title", "Login Page");
        return "login";
    }
}