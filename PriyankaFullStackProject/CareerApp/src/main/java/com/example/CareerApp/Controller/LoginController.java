package com.example.CareerApp.Controller;


import com.example.CareerApp.Model.Student;

import com.example.CareerApp.Repository.StudentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    @Autowired
    private StudentRepository studentRepository;
    @GetMapping("/stud")
    public String showRegister(Model model) {
        model.addAttribute("student", new Student());
        return "login";
    }
    @PostMapping("/login")
    public String loginStudent(@RequestParam String name, @RequestParam String mobile,
                               HttpSession session,Model model) {
        Student student= studentRepository.findByNameAndMobile(name, mobile);

        if (student!= null) {
            session.setAttribute("student", student);
            return "redirect:/profile";
        } else {
            model.addAttribute("error", "Invalid Name or Mobile");
            return "login";
        }
    }
    @GetMapping("/logout")
    public String studentLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/stud";
    }
}