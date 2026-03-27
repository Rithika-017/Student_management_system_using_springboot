package com.project.students.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.students.model.Student;
import com.project.students.repository.StudentRepository;


@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;
    public StudentService(StudentRepository repository){
        this.repository=repository;
    }
    public Student saveStudent(Student student){
        return repository.save(student);
    }
    public List<Student>getAllStudent(){
        return repository.findAll();
    }

    public Student getStudentById(Long id){
        return repository.findById(id).orElse(null);
    }
    public Student updateStudent(Long id,Student student){
        Student existing=repository.findById(id).orElse(null);
        if(existing!=null){
            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            return repository.save(existing);
        }
        return null;
    }

    public void deleteStudent(Long id){
        repository.deleteById(id);

    }
}
