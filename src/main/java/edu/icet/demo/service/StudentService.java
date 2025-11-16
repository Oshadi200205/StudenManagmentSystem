package edu.icet.demo.service;

import edu.icet.demo.entity.StudentEntity;
import edu.icet.demo.model.Student;

import java.util.List;

public interface StudentService {
    void addStudent(Student student);

    List<StudentEntity> getStudent();

    Student updateStudentDetail(Student dto);

    void deleteStudentDetails(String id);
}
