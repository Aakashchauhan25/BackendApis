package com.example.LearningRESTAPIs.service.Impl;

import com.example.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.example.LearningRESTAPIs.dto.StudentDto;
import com.example.LearningRESTAPIs.entity.Student;
import com.example.LearningRESTAPIs.repository.StudentRepository;
import com.example.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {

        List<Student> students =studentRepository.findAll();

        return students.stream() .map(student ->new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();


    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID:" +id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
         Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
         Student student = studentRepository.save(newStudent);

        return modelMapper.map(student,StudentDto.class ) ;
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exist by id" +id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public @Nullable StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID:" +id));

        modelMapper.map(addStudentRequestDto, student);
        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);

    }
}
