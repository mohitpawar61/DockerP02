package com.cfs.dockerp02.controller;

import com.cfs.dockerp02.entity.Student;
import com.cfs.dockerp02.repo.StudentRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    private final StudentRepo studentRepo;

    public StudentController(StudentRepo studentRepo)
    {
        this.studentRepo = studentRepo;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents()
    {
        return studentRepo.findAll();
    }
    @PostMapping("/students/save")
    public Student createStudent(@RequestBody Student student)
    {
        return studentRepo.save(student);
    }
}
