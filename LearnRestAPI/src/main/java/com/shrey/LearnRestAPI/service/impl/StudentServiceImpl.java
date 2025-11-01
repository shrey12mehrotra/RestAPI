package com.shrey.LearnRestAPI.service.impl;

import com.shrey.LearnRestAPI.dto.AddStudentRequestDTO;
import com.shrey.LearnRestAPI.dto.StudentDto;
import com.shrey.LearnRestAPI.entity.Student;
import com.shrey.LearnRestAPI.repository.StudentRepository;
import com.shrey.LearnRestAPI.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students
                .stream()
                .map( student -> new StudentDto(student.getId(), student.getName(), student.getEmail()))
                .toList();
    }

    public StudentDto getStudentById(Long id){
        Student student =  studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("No student found by Id: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDTO addStudentRequestDTO) {
        Student newStudent = modelMapper.map(addStudentRequestDTO, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);

    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exist by ID: " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDTO addStudentRequestDTO) {
        Student student =  studentRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("No student found by Id: " + id));

        modelMapper.map(addStudentRequestDTO, student);
        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student =  studentRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("No student found by Id: " + id));

        updates.forEach((field, value) -> {
            switch (field){
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported.");
            }
        });

        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDto.class);
    }
}


