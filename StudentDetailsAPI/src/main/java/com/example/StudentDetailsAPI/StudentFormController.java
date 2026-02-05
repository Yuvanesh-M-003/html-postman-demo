package com.example.StudentDetailsAPI;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController                // making controller as spring rest api
@RequestMapping("/students")  // base url for all end points in this controller
public class StudentFormController {
    // In - memory
    private List <StudentModel> store = new ArrayList<>();
    //handle post request
    // param extract form , query parameters from the request
    @PostMapping
    public StudentModel addStudent (@RequestParam String name , @RequestParam String dept)
    {
        StudentModel student = new StudentModel(name, dept);
        store.add(student);
        return student;
    }

    @GetMapping
    public List<StudentModel> getStudentModel()
    {
        return store; // return everything so far
    }

}
