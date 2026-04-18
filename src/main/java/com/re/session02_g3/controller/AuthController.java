package com.re.session02_g3.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String showLoginPage(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("loggedUser") != null) {
            return "redirect:/orders";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpServletRequest request
    ) {
        if (isValidCredential(username, password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("loggedUser", username);
            session.setAttribute("role", resolveRole(username));
            return "redirect:/orders";
        }

        request.setAttribute("loginError", "Sai ten dang nhap hoac mat khau.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/login";
    }

    private boolean isValidCredential(String username, String password) {
        return ("admin".equals(username) && "admin123".equals(password))
                || ("staff".equals(username) && "staff123".equals(password));
    }

    private String resolveRole(String username) {
        if ("admin".equals(username)) {
            return "ADMIN";
        }
        return "STAFF";
    }
}
