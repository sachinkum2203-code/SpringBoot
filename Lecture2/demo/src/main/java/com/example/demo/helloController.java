package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // anotation
public class helloController {
    // --> /hello
    // --> /orders

@GetMapping("hello")
    public String hello(){
//        return "Hello sachin How are you ";
    return "<h1>Hello sachin How are you</h1>";
    }

    @GetMapping("bye")
    public String bye(){
    return  "bye sachin ab kal milte hai ";
    }


}
