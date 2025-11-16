package edu.icet.demo.controller;

import edu.icet.demo.entity.StudentEntity;
import edu.icet.demo.model.Student;
import edu.icet.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/add")
    void savedStudent(@RequestBody Student student){
        studentService.addStudent(student);
    }

    @GetMapping("/show")
    List<StudentEntity> showStudent(){
        return studentService.getStudent();
    }

    @PutMapping("/update")
    ResponseEntity<Student> updateStudent(@RequestBody Student dto){
        return ResponseEntity.ok(studentService.updateStudentDetail(dto));
    }

    @DeleteMapping("/delete/{id}")
    String deleteStudent(@PathVariable String id){
        studentService.deleteStudentDetails(id);
        return "Delete Is Successfully";
    }

}
