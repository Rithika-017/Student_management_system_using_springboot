package com.project.students.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.students.model.Student;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{
}
