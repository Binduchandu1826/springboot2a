package com.example.springboot2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;



    public List<Student> getstudentdetails() {
        return studentRepository.findAll();
    }

    public Student getstudentdetailsbyid(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student insertdata(Student student) {
        return studentRepository.save(student);
    }

    public Student updateData(int id, Student student) {

        Student s = studentRepository.findById((long) id).orElse(null);
        s.setAge(student.getAge());
        s.setName(student.getName());

        return studentRepository.save(s);
    }
}