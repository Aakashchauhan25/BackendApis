package com.example.LearningRESTAPIs.controller;

import com.example.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.example.LearningRESTAPIs.dto.StudentDto;
import com.example.LearningRESTAPIs.entity.Student;
import com.example.LearningRESTAPIs.repository.StudentRepository;
import com.example.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor

public class StudentController {
    private final StudentService studentService;



    @GetMapping("/students")
    public ResponseEntity<List<StudentDto>> getAllStudent(){
      //  return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
            return ResponseEntity.ok(studentService.getAllStudents());
    }




    @GetMapping("/students/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));

    }
    @PostMapping("/students")
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));

    }


    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteAStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto){

        return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestDto ));
    }




}
