////package com.example.democurd.service;
////
////public class StudentService {
////}
package com.example.democurd.service;

import com.example.democurd.model.Student;
import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//@Service
//public class StudentService {
//    List<Student> s = new
//            ArrayList<>(Arrays.asList(new Student(1,"tej","java"),
//            new  Student(2,"teju","python"))
//    );
//    public List<Student> getStudent(){
//        return s;
//    }
//}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class StudentService {
    List<Student> s = new
            ArrayList<>(Arrays.asList(new Student(1,"tej","java"),
            new  Student(2,"teju","python"))
    );
    public List<Student> getStudent(){
        return s;
    }

    public Student getStudentByRollno(int rollno) {
        int index=0;
        for(int i=0;i<s.size();i++){
            if(s.get(i).getRno()==rollno){
                index=i;
                break;
            }
        }
        return s.get(index);
    }
}