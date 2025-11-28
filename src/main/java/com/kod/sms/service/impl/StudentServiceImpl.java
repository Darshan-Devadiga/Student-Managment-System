package com.kod.sms.service.impl;

import com.kod.sms.dto.StudentDTO;
import com.kod.sms.entity.Student;
import com.kod.sms.exception.ResourceNotFoundException;
import com.kod.sms.repository.StudentRepository;
import com.kod.sms.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        Student student = new Student();
        BeanUtils.copyProperties(studentDTO, student);
        student.setActive(true); // Default active
        Student savedStudent = studentRepository.save(student);
        return convertToDTO(savedStudent);
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return convertToDTO(student);
    }

    @Override
    public Page<StudentDTO> getAllStudents(String branch, Integer yop, Pageable pageable) {
        Page<Student> students;
        if (branch != null && yop != null) {
            students = studentRepository.findByBranchAndYop(branch, yop, pageable);
        } else if (branch != null) {
            students = studentRepository.findByBranch(branch, pageable);
        } else if (yop != null) {
            students = studentRepository.findByYop(yop, pageable);
        } else {
            students = studentRepository.findAll(pageable);
        }
        return students.map(this::convertToDTO);
    }

    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        student.setFullName(studentDTO.getFullName());
        student.setEmail(studentDTO.getEmail());
        student.setPhone(studentDTO.getPhone());
        student.setBranch(studentDTO.getBranch());
        student.setYop(studentDTO.getYop());
        // active status update logic can be added if needed, or separate API

        Student updatedStudent = studentRepository.save(student);
        return convertToDTO(updatedStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        // Hard delete as per choice, or soft delete by setting active=false
        // student.setActive(false);
        // studentRepository.save(student);
        studentRepository.delete(student);
    }

    private StudentDTO convertToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        BeanUtils.copyProperties(student, dto);
        return dto;
    }
}
