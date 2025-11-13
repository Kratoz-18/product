package com.kratoz.simpeWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet() {

        System.out.println("priyanshu");
        return "welcome to the kratoz";
    }
    @RequestMapping("/about")
    public String about(){
        return "We are learning Spring boot";
    }
}

