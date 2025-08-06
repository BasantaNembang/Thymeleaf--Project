package com.workshop.controller;


import com.workshop.modal.Student;
import com.workshop.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;


    @GetMapping("/")
    public String getHomePage(@RequestParam(value = "sortField", defaultValue = "id", required = false) String sortField,  Model model){
        model.addAttribute("students", studentService.getAllStudent(sortField));
        System.out.println("request Param   "+sortField);
        return "homepage";
    }


    @GetMapping("/addStudent")
    public String getAddFormStd(Model model){
        Student student = new Student();
        model.addAttribute("student", student);
        return "addStudent";
    }


    @PostMapping("/addStudent")
    public String addStudent(@RequestParam("id") int id,
                             @RequestParam("name") String name,
                             @RequestParam("sem") String sem,
                             @RequestParam("address") String address
                             ){
        Student student = new Student();
        student.setId(id);
        student.setAddress(address);
        student.setName(name);
        student.setSem(sem);
        System.out.println(student);
        //service call-> DB save
        studentService.saveStudent(student);

        return "redirect:/";
    }


    @GetMapping("/updateStudent/{id}")
    public String updateStudent(@PathVariable("id") int id, Model model){
       //System.out.println("Id is  -----------> "+ id);

        Student student =  studentService.getStudent(id);
        System.out.println(student);
        model.addAttribute("student", student);
        return "updateStudent";
    }


    @PostMapping("/updateStudent")
    public String updateStudentData(@RequestParam("id") int id,
                                    @RequestParam("name") String name,
                                    @RequestParam("sem") String sem,
                                    @RequestParam("address") String address
    ){
        Student student = new Student();
        student.setId(id);
        student.setAddress(address);
        student.setName(name);
        student.setSem(sem);
        studentService.updateStudent(student);
        return "redirect:/";
    }


    @GetMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable("id") int id){
        studentService.deleteStudent(id);
        return "redirect:/";
    }



}
