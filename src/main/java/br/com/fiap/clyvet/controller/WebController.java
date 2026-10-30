package br.com.fiap.clyvet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
public class WebController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; 
    }

    @GetMapping("/home")
    public String homePage() {
        return "home"; 
    }

    @GetMapping("/linha-do-cuidado")
    public String linhaDoCuidado() {
        return "linha-do-cuidado";
    }
}