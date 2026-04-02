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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class StudentController {
@Autowired
    SkillRepository skillRepository;
    @Autowired
    private StudentRepository studentRepository;
    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("student", new Student());

        model.addAttribute("skill", skillRepository.findAll());
        return "register";
    }

    @PostMapping("/submit")
    public String submitForm(@ModelAttribute Student student, Model model) {
        studentRepository.save(student);
        // Add the student to the model for success page
        model.addAttribute("student", student);

        return "success"; // show success.html
    }


}
