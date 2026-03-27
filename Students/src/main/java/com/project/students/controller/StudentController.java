package com.project.students.controller;
import com.project.students.model.Student;
import com.project.students.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/students")

public class StudentController {
    @Autowired
    private StudentService service;

    @PostMapping
    public Student addStudent(@RequestBody Student student){
        return service.saveStudent(student);
    }
    @GetMapping
    public List<Student>getAllStudents(){
        return service.getAllStudent();
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable long id){
        return service.getStudentById(id);
    }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable long id,@RequestBody Student student){
        return service.updateStudent(id,student);
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable long id){
        service.deleteStudent(id);
        return "Student deleted sucessfully";
    }

}
