package com.example.StudentManagement.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelComeController {

    @GetMapping("/hello")
    public String HelloMen(){
        return "Hello Mihir";
    }
}
