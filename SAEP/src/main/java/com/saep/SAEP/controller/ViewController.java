package com.saep.SAEP.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {


    @GetMapping("/")
    public String redirecionarLogin() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/app/produtos")
    public String produtos() {
        return "produtos";
    }

    @GetMapping("/app/gestao")
    public String gestao() {
        return "gestao";
    }
}
