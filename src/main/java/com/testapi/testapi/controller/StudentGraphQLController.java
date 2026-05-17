package com.testapi.testapi.controller;

import com.testapi.testapi.dto.StudentInput;
import com.testapi.testapi.model.Student;
import com.testapi.testapi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.List;

@Controller
public class StudentGraphQLController {

    @Autowired
    private StudentService service;

    @QueryMapping
    public List<Student> students() {
        return service.getAllStudents();
    }

    @QueryMapping
    public Student studentById(@Argument Long id) {
        return service.getStudentById(id);
    }

    @MutationMapping
    public Student createStudent(@Argument StudentInput student) {

        Student s = new Student();

        s.setFirstName(student.firstName());
        s.setLastName(student.lastName());
        s.setEmail(student.email());
        s.setPhone(student.phone());

        if (student.dateOfBirth() != null) {
            s.setDateOfBirth(LocalDate.parse(student.dateOfBirth()));
        }

        return service.createStudent(s);
    }

    @MutationMapping
    public Student updateStudent(
            @Argument Long id,
            @Argument StudentInput student) {

        Student s = new Student();

        s.setFirstName(student.firstName());
        s.setLastName(student.lastName());
        s.setEmail(student.email());
        s.setPhone(student.phone());

        if (student.dateOfBirth() != null) {
            s.setDateOfBirth(LocalDate.parse(student.dateOfBirth()));
        }

        return service.updateStudent(id, s);
    }

    @MutationMapping
    public String deleteStudent(@Argument Long id) {
        service.deleteStudent(id);
        return "Student deleted successfully";
    }
}
