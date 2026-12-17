package com.example.firstproject;

import org.springframework.stereotype.Component;

@Component
public class Alien
{
    private int age = 1000;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Alien() {
        System.out.println("Alien Object Created..");
    }

    public void code()
    {
        System.out.println("I'm Coding..");
    }
}