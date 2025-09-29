package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserDao userRepository;

    // Show login page
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login"; // login.html
    }

    // Handle login submit (create new user if not found)
    @PostMapping("/submit")
    public String submitLogin(@ModelAttribute User user, HttpSession session) {
        User existingUser = userRepository.findByUsername(user.getUsername());

        if (existingUser == null) {
            // ✅ New user → save to DB
            existingUser = new User();
            existingUser.setUsername(user.getUsername());
            existingUser.setPassword(user.getPassword()); // ⚠ plain text (use encoder in real apps)
            userRepository.save(existingUser);
        } else {
            // ✅ If user exists, check password
            if (!existingUser.getPassword().equals(user.getPassword())) {
                // wrong password → reject
                return "redirect:/login?error";
            }
        }

        // ✅ Login success
        session.setAttribute("loggedInUser", existingUser);
        return "redirect:/home";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
