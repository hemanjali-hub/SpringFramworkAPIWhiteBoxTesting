package com.spring.whitebox.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {

    @Autowired
    GreetingBean greeting;

    AtomicLong atomicLong=new AtomicLong();

    @GetMapping("/greeting")
    public GreetingBean getGreeting(@RequestParam(value="name")String name){
        greeting.setId((int) atomicLong.incrementAndGet());
        greeting.setGreeting("Hi, "+name+". Welcome to signing page");

        return greeting;

    }
}
