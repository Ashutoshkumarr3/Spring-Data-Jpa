package com.ashu.SpringJPA_01.controller;

import com.ashu.SpringJPA_01.entity.Student;
import com.ashu.SpringJPA_01.srvice.StudentService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;

@RestController
@RequestMapping("api/std")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/save")
    public Student createStudent(@RequestBody Student student){
        return service.saveStudent(student);
    }

    @GetMapping("/all")
    public List<Student>getAllStudents(){


//       List<Student>allStudentsData =
        return service.getAllStudentsData();
//       return allStudentsData;
    }

    @GetMapping("/{id}")
    public Student getStudentByID(@PathVariable Integer id){


            return service.getStudentById(id);
    };

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id,@RequestBody Student student){

//      Student updateStudent =  service.updateStudent(id, student);
//      return updateStudent;
        return service.updateStudent(id, student);


    }
//    @DeleteMapping("/{id}")
//    public String deleteStudent(@PathVariable Integer id) {
//        service.deleteStudentById(id);
//        return "Student with ID " + id + " has been deleted successfully.";
//    }

    @DeleteMapping("/{id}")
    public Student deleteStudent(@PathVariable Integer id)   {
        return service.deleteStudentById(id);
    }

}
