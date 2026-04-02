package com.example.CareerApp.Controller;

import com.example.CareerApp.Model.Skill;
import com.example.CareerApp.Model.Student;
import com.example.CareerApp.Repository.SkillRepository;
import com.example.CareerApp.Repository.StudentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private StudentRepository studentRepository;

    // Admin login page
    @GetMapping("/login")
    public String adminLoginPage() {
        return "admin-login";
    }


    @PostMapping("/login")
    public String adminLogin(@RequestParam String username,
                             @RequestParam String password,
                             HttpSession session,
                             Model model) {

        if (username.equals("admin") && password.equals("admin123")) {
            session.setAttribute("admin", "ADMIN");
            return "redirect:/admin/dashboard";
        } else {
            model.addAttribute("error", "Invalid Admin Credentials");
            return "admin-login";
        }
    }

    // Admin dashboard
    @GetMapping("/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        model.addAttribute("student", studentRepository.findAll());
        return "admin-dashboard";
    }


    @GetMapping("/delete/{mobile}")
    public String deleteStudent(@PathVariable String mobile,
                             HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        studentRepository.deleteById(mobile);
        return "redirect:/admin/dashboard";
    }
    @GetMapping("/logout")
    public String adminLogout(HttpSession session){
        session.invalidate();
        return "redirect:/admin/login";
    }

    @GetMapping("/search")
    @ResponseBody
    public List<Student> liveSearch(@RequestParam("keyword") String keyword) {

        System.out.println("Keyword = " + keyword); // DEBUG

        if (keyword == null || keyword.trim().isEmpty()) {
            return studentRepository.findAll();
        }
        return studentRepository.searchStudents(keyword);
    }
    @GetMapping("/mail-form/{email}")
    public String openMailForm(@PathVariable String email, Model model) {
        model.addAttribute("email", email);
        return "mail-form";
    }

    @Autowired
    private JavaMailSender mailSender;

    @PostMapping("/send-mail")
    public String sendMail(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String message,
            Model model) {

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(to);
        mail.setSubject(subject);
        mail.setText(message);

        mailSender.send(mail);

        model.addAttribute("msg", "Mail sent successfully");
        return "mail-success";
    }
    @Autowired
    private SkillRepository skillRepository;

    @GetMapping("/addSkill")
    public String showSkillForm(Model model) {
        model.addAttribute("skill", new Skill());
        return "addskill";
    }
    @PostMapping("/saveSkill")
    public String saveSkill(@ModelAttribute Skill skill) {
        skillRepository.save(skill);
        return "redirect:/admin/addSkill";
    }
}

