package com.example.Project1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Project1Application {

    public static void main(String[] args) {
// it connectes to the IOC container
        ApplicationContext ac = SpringApplication.run(Project1Application.class, args);
//Inside the IOC containerr i need Student1 object	
        Student1 st = ac.getBean(Student1.class);
        System.out.println("Name: " + st.getName());
        System.out.println("City: " + st.getCity());
        System.out.println("Rollno: " + st.getRollno());
        st.uselaptop();

    }

}