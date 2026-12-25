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

    @GetMapping("/quiz")
    public String quiz(Model model){
        model.addAttribute("question", "Apakah warna bendera Malaysia?");
        model.addAttribute("optionA", "Merah, Putih, Biru, Kuning");
        model.addAttribute("optionB", "Merah, Putih, Hijau, Kuning");
        model.addAttribute("optionC", "Biru, Putih, Merah, Jingga");
        return "quiz";
    }
}