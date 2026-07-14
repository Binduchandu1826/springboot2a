package com.example.springboot2;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/fetch")
    public List<Student> getstudentdetails() {
        return studentService.getstudentdetails();
    }

    @GetMapping("/fetch/{id}")
    public Student getstudentdetailsbyid(@PathVariable Long id) {
        return studentService.getstudentdetailsbyid(id);
    }

    @PostMapping("/insert")
    public Student insertdata(@RequestBody Student student) {
        return studentService.insertdata(student);
    }

    @GetMapping("/csrf")
    public CsrfToken gettoken(HttpServletRequest demo) {
        return (CsrfToken) demo.getAttribute("_csrf");
    }
    @PutMapping("/update/{id}")
    public Student updateData(@PathVariable int id, @RequestBody Student student) {
        return studentService.updateData(id, student);
    }
}