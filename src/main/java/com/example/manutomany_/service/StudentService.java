package com.example.manutomany_.service;


import com.example.manutomany_.entity.Student;
import com.example.manutomany_.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    public String deleteStudent(Long id){
        studentRepository.deleteById(id);
        return "Student deleted";
    }
}

