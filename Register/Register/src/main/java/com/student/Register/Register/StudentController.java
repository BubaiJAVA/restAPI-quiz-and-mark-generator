package com.student.Register.Register;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class StudentController {
    @Autowired
    StudentRepo Repo;
    @RequestMapping("/")
    public String homePage(){
        return "home page... for register";
    }
    @PostMapping("addStudent")
    public String addStudentDetails(@RequestBody List<StudentRegistration> srs){

        Repo.saveAll(srs);
        return"Student Registration Done";
    }
    @GetMapping("showRegisteredStudent")
    public List<StudentRegistration> showRegisteredStudent(){
        return Repo.findAll();
    }
    @GetMapping("studentDetails")
    public StudentRegistration getDetails(@RequestParam("sId") int s_id){
       StudentRegistration sreg= Repo.findStudent(s_id);
       return sreg;
    }

    @GetMapping("getStudentName")
    public String getStudName(@RequestParam("variable") int sid){
        StudentRegistration SGR=Repo.findStudentName(sid);
        return SGR.getStudentName();

    }
}
