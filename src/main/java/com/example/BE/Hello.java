package com.example.BE;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @RequestMapping("/")
    String hello(){
        return "Hi There I am using BackEnd";
    }
}
