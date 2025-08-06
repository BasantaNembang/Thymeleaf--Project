package com.workshop.service;


import com.workshop.modal.Student;
import com.workshop.repository.StudentReposistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentReposistory reposistory;


    public void saveStudent(Student student){
        reposistory.save(student);
    }



    //sorting
    public List<Student> getAllStudent(String id){
        return reposistory.findAll(Sort.by(id));
    }


    public Student getStudent(int id){
      Student student =  reposistory.findById(id).get();
      if(student==null){
          throw new RuntimeException("No data found");
      }
      return student;
    }

    public void updateStudent(Student student){
        Student student1 =  reposistory.findById(student.getId()).get();
        student1.setId(student.getId());
        student1.setSem(student.getSem());
        student1.setName(student.getName());
        student1.setAddress(student.getAddress());
        reposistory.save(student1);
    }


     public void deleteStudent(int id){
        reposistory.deleteById(id);
     }


     public List<Student> sortStudent(String filed, String order){
         Sort sort = order.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(filed).ascending() :
                 Sort.by(filed).descending();
         List<Student> students = reposistory.findAll(sort);
         return students;
     }



}
