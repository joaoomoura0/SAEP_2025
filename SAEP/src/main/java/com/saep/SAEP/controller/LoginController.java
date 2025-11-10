package com.saep.SAEP.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.saep.SAEP.model.Usuario;
import com.saep.SAEP.service.UsuarioService;

@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String efetuarLogin(@RequestParam String email,
                               @RequestParam String senha,
                               Model model) {

        Usuario usuario = usuarioService.buscarPorEmail(email);

        if (usuario != null && usuario.getSenha().equals(senha)) {
            model.addAttribute("usuario", usuario);
            return "redirect:/home";
        } else {
            model.addAttribute("erro", "E-mail ou senha inválidos!");
            return "login";
        }
    }
}
