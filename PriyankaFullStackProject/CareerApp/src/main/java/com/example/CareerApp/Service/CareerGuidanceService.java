package com.example.CareerApp.Service;

import com.example.CareerApp.Model.CareerResult;
import com.example.CareerApp.Model.Student;
import com.example.CareerApp.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CareerGuidanceService {
    @Autowired
    private StudentRepository studentRepository;

    public CareerResult predictCareer(Student s) {

        CareerResult result = new CareerResult();


        String skills = s.getSkills() != null ? s.getSkills().toLowerCase() : "";
        String interest = s.getInterest() != null ? s.getInterest().toLowerCase() : "";
        int marks = s.getMarks();

            if (marks >= 75 && skills.contains("java") && interest.contains("programming")) {
                result.setField("Software Developer / Java Developer");
                result.setDescription(
                        "You should focus on Java, Spring Boot, Microservices, and DSA. " +
                                "This field has high demand in IT industry."
                );
            } else if (marks >= 70 && skills.contains("python") && interest.contains("data")) {
                result.setField("Data Analyst");
                result.setDescription(
                        "You should learn SQL, Excel, Python, Power BI, and statistics. " +
                                "This career suits analytical thinkers."
                );
            } else if (marks >= 70 && skills.contains("python") && skills.contains("ml")) {
                result.setField("Machine Learning Engineer");
                result.setDescription(
                        "You should focus on Python, Machine Learning algorithms, AI, and data science projects."
                );
            } else if (skills.contains("html") && skills.contains("css") && skills.contains("javascript")) {
                result.setField("Front-End Developer");
                result.setDescription(
                        "You should learn JavaScript, React, Angular, and UI frameworks."
                );
            } else if (skills.contains("html") && skills.contains("css")) {
                result.setField("Web Designer");
                result.setDescription(
                        "You should focus on UI/UX design, Bootstrap, Figma, and responsive layouts."
                );
            } else if (skills.contains("spring") || skills.contains("backend")) {
                result.setField("Back-End Developer");
                result.setDescription(
                        "You should focus on Spring Boot, REST APIs, databases, and security."
                );
            } else if (skills.contains("sql") && interest.contains("database")) {
                result.setField("Database Administrator");
                result.setDescription(
                        "You should focus on SQL, PL/SQL, database optimization, and data security."
                );
            } else if (skills.contains("android") || skills.contains("flutter")) {
                result.setField("Mobile App Developer");
                result.setDescription(
                        "You should focus on Android, Flutter, Firebase, and mobile UI design."
                );
            } else if (skills.contains("cyber") || interest.contains("security")) {
                result.setField("Cyber Security Analyst");
                result.setDescription(
                        "You should learn ethical hacking, networking, penetration testing, and security tools."
                );
            } else if (skills.contains("cloud") || interest.contains("aws")) {
                result.setField("Cloud Engineer");
                result.setDescription(
                        "You should focus on AWS, Azure, DevOps, Docker, and cloud architecture."
                );
            } else if (interest.contains("testing") || skills.contains("selenium")) {
                result.setField("Software Tester / QA Engineer");
                result.setDescription(
                        "You should focus on manual testing, automation testing, Selenium, and test frameworks."
                );
            } else if (interest.contains("management")) {
                result.setField("MBA / Management");
                result.setDescription(
                        "You should prepare for CAT, CMAT, XAT, or MBA entrance exams."
                );
            } else if (interest.contains("government")) {
                result.setField("Government Exams");
                result.setDescription(
                        "You should prepare for UPSC, SSC, Banking, Railways, or State exams."
                );
            } else if (marks < 50) {
                result.setField("Skill Development Recommended");
                result.setDescription(
                        "You should focus on improving core skills, certifications, and practical projects."
                );
            } else {
                result.setField("Career Counseling Recommended");
                result.setDescription(
                        "Based on current data, detailed counseling is suggested for better guidance."
                );
            }

            s.setCareerField(result.getField());
            s.setCareerDescription(result.getDescription());
            studentRepository.save(s);

            return result;
        }

    }