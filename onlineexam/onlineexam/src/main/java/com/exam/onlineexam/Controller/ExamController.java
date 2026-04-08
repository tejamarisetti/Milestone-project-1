package com.exam.onlineexam.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.*;

@Controller
public class ExamController {

    // In-memory user score storage (demo purpose)
    private final Map<String, Integer> userScores = new LinkedHashMap<>();

    // Redirect root URL → start exam
    @GetMapping("/")
    public String home() {
        return "redirect:/start-exam";
    }

    // -----------------------------
    // START EXAM PAGE
    // -----------------------------
    @GetMapping("/start-exam")
    public String startExam(Model model) {
        model.addAttribute("questions", getQuestions());
        return "start-exam";
    }

    // -----------------------------
    // SUBMIT EXAM
    // -----------------------------
    @PostMapping("/submit-exam")
    public String submitExam(@RequestParam Map<String, String> allParams,
            Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        int score = calculateScore(allParams);

        // Save score (simulating database)
        userScores.put(principal.getName(), score);

        return "redirect:/dashboard";
    }

    // -----------------------------
    // DASHBOARD
    // -----------------------------
    @GetMapping("/dashboard")
    public String viewDashboard(Model model, Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        int score = userScores.getOrDefault(principal.getName(), 0);
        int totalQuestions = getQuestions().size();

        model.addAttribute("score", score);
        model.addAttribute("totalQuestions", totalQuestions);

        return "dashboard";
    }

    // -----------------------------
    // LOGOUT SUCCESS PAGE
    // -----------------------------
    @GetMapping("/logout-success")
    public String logoutPage() {
        return "logout";
    }

    // =====================================================
    // FULL STACK USING JAVA QUESTIONS
    // =====================================================
    private List<Question> getQuestions() {

        return List.of(
                new Question(1, "Which framework is commonly used for building REST APIs in Java?", List.of(
                        new Option("correct", "Spring Boot"),
                        new Option("wrong", "React"),
                        new Option("wrong", "Bootstrap")
                )),
                new Question(2, "Which annotation is used to define a REST controller in Spring Boot?", List.of(
                        new Option("correct", "@RestController"),
                        new Option("wrong", "@Entity"),
                        new Option("wrong", "@Autowired")
                )),
                new Question(3, "Which database is commonly used with Java Full Stack applications?", List.of(
                        new Option("correct", "MySQL"),
                        new Option("wrong", "HTML"),
                        new Option("wrong", "CSS")
                )),
                new Question(4, "Which technologies are used for frontend development in Java Full Stack?", List.of(
                        new Option("correct", "HTML, CSS, JavaScript"),
                        new Option("wrong", "Hibernate"),
                        new Option("wrong", "JPA")
                )),
                new Question(5, "Which build tool is commonly used in Spring Boot projects?", List.of(
                        new Option("correct", "Maven"),
                        new Option("wrong", "Tomcat"),
                        new Option("wrong", "Servlet")
                ))
        );
    }

    // -----------------------------
    // Calculate Score
    // -----------------------------
    private int calculateScore(Map<String, String> answers) {

        int score = 0;

        for (String value : answers.values()) {
            if ("correct".equalsIgnoreCase(value)) {
                score++;
            }
        }

        return score;
    }

    // =====================================================
    // INNER HELPER CLASSES
    // =====================================================
    public static class Question {

        private final int id;
        private final String text;
        private final List<Option> options;

        public Question(int id, String text, List<Option> options) {
            this.id = id;
            this.text = text;
            this.options = options;
        }

        public int getId() {
            return id;
        }

        public String getText() {
            return text;
        }

        public List<Option> getOptions() {
            return options;
        }
    }

    public static class Option {

        private final String value;
        private final String text;

        public Option(String value, String text) {
            this.value = value;
            this.text = text;
        }

        public String getValue() {
            return value;
        }

        public String getText() {
            return text;
        }
    }
}
