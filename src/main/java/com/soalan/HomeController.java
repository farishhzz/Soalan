package com.soalan;
import java.util.Map;
import java.time.LocalDate;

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
    public String quiz(Model model) {
        String[] todayQuestions = new String[10];
        String[][] todayOptions = new String[10][];
        int start = todayStart();

        for (int i = 0; i < 10; i++) {
            int index = (start + i) % questions.length;
            todayQuestions[i] = questions[index];
            todayOptions[i] = options[index];
        }

        model.addAttribute("questions", todayQuestions);
        model.addAttribute("options", todayOptions);
        return "quiz";
    }

    @PostMapping("/quiz")
    public String checkAnswer(@RequestParam Map<String, String> form, Model model) {
        int score =0;
        int start = todayStart();
        String[] feedback = new String[10];
        for (int i = 0; i < questions.length; i++){
            int index = (start + i) % questions.length;
            String picked = form.get("q" + i);
            if (correctAnswers[index].equals(picked)){
                score++;
                feedback[i] = "Soalan " + (i + 1) + " : " + questions[index] + " : Betul!";
            } else {
                int correct = Integer.parseInt(correctAnswers[index]);
                feedback[i] = "Soalan " + (i + 1) + " : " + questions[index] + " : Salah. Jawapan: " + options[index][correct];
            }
        }
        model.addAttribute("score", score); 
        model.addAttribute("total", 10);
        model.addAttribute("feedback", feedback);
        return "result";
    }

    private int todayStart(){
        long day = LocalDate.now().toEpochDay();
        return (int) ((day*10)) % questions.length;
    }
}