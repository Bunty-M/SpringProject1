package com.example.Project1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student1 {
 int rollno=123;
 String name="Raghavendra";
 String city="HUbli";

 Laptop1 l1;
 @Autowired
    public Student1(Laptop1 l2){
        l1=l2;
    }

 public void uselaptop(){
     l1.work();
 }







    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
