//package com.example.democurd.controller;
//
//public class StudentController {
//
//}
package com.example.democurd.controller;

import com.example.democurd.model.Student;
import com.example.democurd.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//@RestController
//public class StudentController {
//
//    @Autowired
//    StudentService stc;
//
//    @GetMapping("/Students")
//    public List<Student> getStudent(){
//        return stc.getStudent();
//    }
//}


import java.util.List;
@RestController
public class StudentController {

    @Autowired
    StudentService stc;

    @GetMapping("/Students")
    public List<Student> getStudent(){
        return stc.getStudent();
    }

    @GetMapping("Students/{rno}")
    public Student getStudentByRollno(@PathVariable("rno") int rollno){
        return stc.getStudentByRollno(rollno);
    }
}