package com.shrey.LearnRestAPI.service;

import com.shrey.LearnRestAPI.dto.AddStudentRequestDTO;
import com.shrey.LearnRestAPI.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {

     List<StudentDto> getAllStudents();

     StudentDto getStudentById(Long id);

     StudentDto createNewStudent(AddStudentRequestDTO addStudentRequestDTO);

     void deleteStudentById(Long id);

     StudentDto updateStudent(Long id, AddStudentRequestDTO addStudentRequestDTO);

     Object updatePartialStudent(Long id, Map<String, Object> updates);
}


