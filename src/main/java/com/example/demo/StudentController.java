package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    @GetMapping("students")
    public ResponseEntity<Student> getStudent()
    {
        Student student=new Student(1,"Manikandan","S");
        return new ResponseEntity<>(student, HttpStatus.OK);
    }
    @GetMapping("studentlist")
    public  ResponseEntity<List<Student>>getStudents()
    {
        List<Student> studentList=new ArrayList<>();
        studentList.add(new Student(1,"Aarockya","Raj"));
        studentList.add(new Student(2,"Elangovan","S"));
        studentList.add(new Student(3,"Manikandan","S"));
        return new ResponseEntity<>(studentList,HttpStatus.OK);
    }

    @GetMapping("{id}/{firstName}/{lastName}")
    public ResponseEntity<Student> studentPathVariable(@PathVariable("id") int studentId,
                                                       @PathVariable("firstName") String firstName,
                                                       @PathVariable("lastName") String lastName)
    {
        Student student=new Student(studentId,firstName,lastName);
        return ResponseEntity.ok(student);
    }

    @GetMapping("query")
    public ResponseEntity<Student>StudentRequestVariable(@RequestParam int studentId,
                                                         @RequestParam String firstName,
                                                         @RequestParam String lastName){
        Student student=new Student(studentId,firstName,lastName);
        return ResponseEntity.ok(student);
    }
    @PostMapping("create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        System.out.println(student.getId());
        System.out.println(student.getFirstName());
        System.out.println(student.getLastName());
        return
                ResponseEntity.ok(student);
    }
    @PutMapping("{id}/update")
    public ResponseEntity updateStudent(@PathVariable("id") int studentId,@RequestBody Student student){
        return ResponseEntity.accepted().body("not found");
    }
}