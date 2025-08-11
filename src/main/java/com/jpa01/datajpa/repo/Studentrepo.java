package com.jpa01.datajpa.repo;

import com.jpa01.datajpa.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Studentrepo extends JpaRepository<Student , Long> {
    List<Student> findByNameContainingIgnoreCase(String name);
}
