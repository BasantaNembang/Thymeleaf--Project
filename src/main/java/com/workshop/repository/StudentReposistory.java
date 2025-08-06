package com.workshop.repository;


import com.workshop.modal.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentReposistory extends JpaRepository<Student, Integer> {
}
