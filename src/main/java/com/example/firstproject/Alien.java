package com.example.firstproject;

public class Alien {
    private Laptop laptop;

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public void code() {
        laptop.compile();
        System.out.println("Coding...");
    }
}