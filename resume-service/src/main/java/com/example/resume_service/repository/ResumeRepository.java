package com.example.resume_service.repository;

//public class ResumeRepository {
//}

import com.example.resume_service.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByUserId(Long userId);
}