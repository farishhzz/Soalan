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
            "Apakah tempat yang paling dalam di dunia?",
            "Apakah warna yang berada di bahagian paling atas pelangi?",
            "Negara manakah yang menempatkan Piramid Agung Giza? (Great Pyramid of Giza)",
            "Apakah tulang yang paling panjang dalam tubuh manusia?",
            "Siapakah pelukis lukisan Mona Lisa?",
            "Negara manakah yang menghadiahkan Patung Liberty (Statue of Liberty) kepada Amerika Syarikat?",
            "Bahasa apakah yang mempunyai jumlah penutur asli paling ramai di dunia?",
            "Siapakah yang mengemukakan Teori Relativiti? (Theory of Relativity)",
            "Apakah yang disimpan oleh unta di dalam bonggolnya?",
            "Apakah organ dalaman manusia yang paling besar berdasarkan berat?",
            "Apakah negara yang paling kecil di dunia?",
            "Apakah simbol kimia bagi emas?",
            "Berapakah jumlah sisi yang dimiliki oleh sebuah heksagon?",
            "Apakah ibu negara Australia?",
            "Siapakah penulis karya Romeo dan Juliet?",
            "Apakah mata wang rasmi negara Jepun?",
            "Gas apakah yang diwakili oleh formula kimia CO₂?",
            "Misi angkasa lepas manakah yang pertama membawa manusia ke Bulan?",
            "Mana satukah haiwan yang tidak boleh berjalan mengundur.",
            "Hutan paya bakau terbesar di Semenanjung Malaysia terletak di negeri mana?",
            "Apakah warna yang berada di bahagian paling atas pelangi?",
            "Pyrophobia ialah ketakutan terhadap apa?"

    };

    private String[][] options = {
            { "Merah, Putih, Biru, Kuning", "Merah, Putih, Hijau, Kuning", "Biru, Putih, Merah, Jingga" },
            { "Bumi", "Musytari", "Zuhal" },
            { "Tokyo", "Kyoto", "Osaka" },
            { "George R.R. Martin", "Stephen King", "J.K. Rowling" },
            { "Diurnal", "Nocturnal", "Crepuscular" },
            { "1", "2", "3" },
            { "Matahari", "Karbon Dioksida", "Nasi" },
            { "Bank Islam Malaysia", "Bank Rakyat Malaysia", "Bank Negara Malaysia" },
            { "4", "5", "6" },
            { "Grand Canyon", "Mariana Trench", "Dead Sea" },
            { "Merah, Jingga, Kuning", "Ungu, Biru, Hijau", "Hijau, Kuning, Jingga" },
            { "Mesir", "Mexico", "Greece" },
            { "Femur", "Tibia", "Humerus" },
            { "Vincent van Gogh", "Pablo Picasso", "Leonardo da Vinci" },
            { "Perancis", "Itali", "Jerman" },
            { "Bahasa Inggeris", "Bahasa Mandarin", "Bahasa Sepanyol" },
            { "Isaac Newton", "Albert Einstein", "Galileo Galilei" },
            { "Air", "Lemak", "Makanan" },
            { "Jantung", "Paru-paru", "Hati" },
            { "Monaco", "Vatican City", "Nauru" },
            { "Au", "Ag", "Fe" },
            { "5", "8", "6" },
            { "Sydney", "Melbourne", "Canberra" },
            { "Charles Dickens", "William Shakespeare", "Jane Austen" },
            { "Yen", "Won", "Yuan" },
            { "Oksigen", "Karbon Dioksida", "Nitrogen" },
            { "Apollo 11", "Apollo 13", "Gemini 8" },
            { "Kanggaru", "Kucing", "Gajah" },
            { "Johor", "Perak", "Pahang" },
            { "Merah", "Ungu", "Biru" },
            { "Ketinggian", "Air", "Api" }

    };

    private String[] correctAnswers = { "0", "1", "0", "2", "1", "1", "0", "2", "0", "1", "0", "0", "0", "2", "0", "1", "1", "1", "2", "1", "0", "2", "2", "1", "0", "1", "0", "0", "1", "0", "2" };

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
        int score = 0;
        int start = todayStart();
        String[] feedback = new String[10];
        for (int i = 0; i < 10; i++) {
            int index = (start + i) % questions.length;
            String picked = form.get("q" + i);
            if (correctAnswers[index].equals(picked)) {
                score++;
                feedback[i] = "Soalan " + (i + 1) + " : " + questions[index] + " : Betul!";
            } else {
                int correct = Integer.parseInt(correctAnswers[index]);
                feedback[i] = "Soalan " + (i + 1) + " : " + questions[index] + " : Salah. Jawapan: "
                        + options[index][correct];
            }
        }
        model.addAttribute("score", score);
        model.addAttribute("total", 10);
        model.addAttribute("feedback", feedback);
        return "result";
    }

    private int todayStart() {
        long day = LocalDate.now().toEpochDay();
        return (int) ((day * 10)) % questions.length;
    }
}