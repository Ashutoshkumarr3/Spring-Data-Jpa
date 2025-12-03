package com.ashu.SpringJPA_01.srvice;

import com.ashu.SpringJPA_01.entity.Student;
import com.ashu.SpringJPA_01.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    StudentRepo studentRepo;

    public Student saveStudent(Student student){
        return studentRepo.save(student);
    }

    public List<Student>getAllStudentsData(){

        List<Student> list=studentRepo.findAll();
        return list;

    }

    public Student getStudentById(Integer id){
        Optional<Student> byId= studentRepo.findById(id);

        Student student=byId.get();
        return student;
    }

    public Student updateStudent(Integer id, Student student){
        Optional<Student>studentById=studentRepo.findById(id);

        Student stud=null;

        if(studentById.isPresent()){
            Student dbStudentObject=  studentById.get();
            dbStudentObject.setAge(student.getAge());
            dbStudentObject.setEmail(student.getEmail());
            dbStudentObject.setName(student.getName());
            stud = studentRepo.save(dbStudentObject);
        }

        else {
            System.out.println("Data is not present in DB");
        }

        return stud;
    }
//    public void deleteStudentById(Integer id) {
//        if (!studentRepo.existsById(id)) {
//            throw new RuntimeException("Student not found with ID: " + id);
//        }
//        studentRepo.deleteById(id);
//    }

    public Student deleteStudentById(Integer id) {
        Optional<Student> optionalStudent = studentRepo.findById(id);

        if (!optionalStudent.isPresent()) {
            throw new RuntimeException("Student not found with ID: " + id);
        }

        Student student = optionalStudent.get();
        studentRepo.deleteById(id);
        return student;
    }

    public  Student getStudentHeight(Integer height){
        if (height==null){
            System.out.println("Not found");
        }

 

    }
}
