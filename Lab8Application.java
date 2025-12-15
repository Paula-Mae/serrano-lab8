package com.example.project.core; 

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication 
public class ApplicationBootstrap {

   
    public static void main(String[] startupArguments) {
       
        SpringApplication.run(ApplicationBootstrap.class, startupArguments);
    }

}