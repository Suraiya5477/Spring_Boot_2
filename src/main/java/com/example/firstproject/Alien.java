package com.example.firstproject;

import org.springframework.stereotype.Component;

@Component
public class Alien
{
    private int age;
    private Computer com;
    private Desktop desktop;
    




    public Desktop getDesktop() {
        return desktop;
    }





    public void setDesktop(Desktop desktop) {
        this.desktop = desktop;
    }





    public Computer getCom() {
        return com;
    }





    public void setCom(Computer com) {
        this.com = com;
    }





    public Alien() {
        System.out.println("Alien Object Created..");
    }





    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void code()
    {
        System.out.println("I'm Coding..");

        com.compile();
        desktop.compile();
    }
}