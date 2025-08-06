package com.workshop.modal;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    private int id;
    private String name;
    private String sem;
    private String address;

   //setter
   public void setName(String name){
       this.name=name;
   }

    public void setId(int id){
        this.id=id;
    }

    public void setSem(String sem){
        this.sem=sem;
    }

    public void setAddress(String address){
        this.address=address;
    }


    //getter
    public String getName(){
       return name;
    }

    public String getSem(){
        return sem;
    }

    public int getId(){
        return id;
    }

    public String getAddress(){
        return address;
    }


    //print the class object


    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", sem='" + sem + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
