package com.example.CareerApp.Controller;

import com.example.CareerApp.Model.CareerResult;
import com.example.CareerApp.Model.Student;
import com.example.CareerApp.Repository.SkillRepository;
import com.example.CareerApp.Repository.StudentRepository;
import com.example.CareerApp.Service.CareerGuidanceService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ProfileController {
    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        if (student == null) {
            return "redirect:/login";
        }
        model.addAttribute("student", student);
        return "profile";
    }


    @Autowired
    private CareerGuidanceService careerService;

    @GetMapping("/career")
    public String careerGuidance(HttpSession session, Model model) {

        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return "redirect:/login";
        }

        String mobile = student.getMobile();

        student = studentRepository.findById(mobile).get();

        CareerResult result = careerService.predictCareer(student);

        model.addAttribute("student", student);
        model.addAttribute("career", result);

        return "career-result";
    }

}