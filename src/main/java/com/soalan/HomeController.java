package com.soalan;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private String[] questions = {
        "Apakah warna bendera Malaysia?",
        "Planet mana yang paling besar dalam sistem suria kita?",
        "Apakah ibu negara Jepun?",
        "Siapakah penulis novel 'Harry Potter'?",
        "Haiwan yang tidur pada waktu siang dan aktif pada waktu malam dipanggil?",
        "Apakah nombor perdana terkecil?",
        "Apakah sumber tenaga pertama bagi proses fotosintesis?",
        "Siapakah pengeluar wang kertas Malaysia?",
        "Tahun lompat berlaku setiap berapa tahun?",
        "Apakah tempat yang paling dalam di dunia?"
    };

    private String[][] options = {
        {"Merah, Putih, Biru, Kuning", "Merah, Putih, Hijau, Kuning", "Biru, Putih, Merah, Jingga"},
        {"Bumi", "Musytari", "Zuhal"},
        {"Tokyo", "Kyoto", "Osaka"},
        {"George R.R. Martin", "Stephen King", "J.K. Rowling"},
        {"Diurnal", "Nocturnal", "Crepuscular"},
        {"1", "2", "3"},
        {"Matahari", "Karbon Dioksida", "Nasi"},
        {"Bank Islam Malaysia", "Bank Rakyat Malaysia", "Bank Negara Malaysia"},
        {"4", "5", "6"},
        {"Grand Canyon", "Mariana Trench", "Dead Sea"}
    };

    private String[] correctAnswers = {"0", "1", "0", "2", "1", "1", "0", "2", "0", "1"};

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Hai, selamat datang ke Soalan!");
        model.addAttribute("name", "Farish");
        return "index";
    }

    @GetMapping("/quiz")
    public String quiz(Model model){
        model.addAttribute("questions", questions);
        model.addAttribute("options", options);
        return "quiz";
    }

    @PostMapping("/quiz")
    public String checkAnswer(@RequestParam Map<String, String> form, Model model) {
        int score =0;
        for (int i = 0; i < questions.length; i++){
            String picked = form.get("q" + i);
            if (String.valueOf(correctAnswers[i]).equals(picked)){
                score++;
            }
        }
        model.addAttribute("score", score); 
        model.addAttribute("total", questions.length);
        return "result";
    }
}