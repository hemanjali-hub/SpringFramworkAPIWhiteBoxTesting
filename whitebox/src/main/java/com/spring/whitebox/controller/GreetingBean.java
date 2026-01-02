package com.spring.whitebox.controller;

import org.springframework.stereotype.Component;

@Component
public class GreetingBean {

    private int id;
    private String greeting;

    public int getId() {
        return id;
    }

    public String getGreeting() {
        return greeting;
    }

    public void setGreeting(String greeting) {
        this.greeting = greeting;
    }

    public void setId(int id) {
        this.id = id;
    }


}
