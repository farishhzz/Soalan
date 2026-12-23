package com.soalan;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Hai, selamat datang ke Soalan!");
        model.addAttribute("name", "Farish");
        return "index";
    }
}