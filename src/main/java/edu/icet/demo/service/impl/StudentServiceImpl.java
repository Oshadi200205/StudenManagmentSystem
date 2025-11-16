package edu.icet.demo.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.icet.demo.entity.StudentEntity;
import edu.icet.demo.model.Student;
import edu.icet.demo.repository.StudentRepository;
import edu.icet.demo.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    ObjectMapper mapper;


    @Override
    public void addStudent(Student student) {
        StudentEntity studentEntity = mapper.convertValue(student, StudentEntity.class);
        studentRepository.save(studentEntity);
        log.info("Student Entity is: {} ",studentEntity);
    }

    @Override
    public List<StudentEntity> getStudent() {
        return (List<StudentEntity>) studentRepository.findAll();
    }

    @Override
    public Student updateStudentDetail(Student dto) {
        StudentEntity updateStudentEntity = mapper.convertValue(dto, StudentEntity.class);
        studentRepository.save(updateStudentEntity);
        log.info("Update Your New Details: {}",updateStudentEntity);
        return mapper.convertValue(updateStudentEntity, Student.class);
    }

    @Override
    public void deleteStudentDetails(String id) {
        studentRepository.deleteById(id);
        log.info("Delete Successfully: {}",id);
    }


}
