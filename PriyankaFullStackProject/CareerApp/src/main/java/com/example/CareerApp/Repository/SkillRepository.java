package com.example.CareerApp.Repository;



import com.example.CareerApp.Model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillRepository extends JpaRepository<Skill, Integer> {
}

