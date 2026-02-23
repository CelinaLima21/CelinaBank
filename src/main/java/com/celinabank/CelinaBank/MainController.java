package com.celinabank.CelinaBank;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String home() {
        return "index"; // Aponta para templates/index.html
    }

    @GetMapping("/cadastro")
    public String cadastro() {
        return "cadastro"; // Aponta para templates/cadastro.html
    }

    @GetMapping("/emprestimos")
    public String emprestimos() {
        return "emprestimos"; // Aponta para templates/emprestimos.html
    }
}