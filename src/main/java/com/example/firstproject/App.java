package com.example.firstproject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext factory = new ClassPathXmlApplicationContext("spring.xml");

        Alien obj1 = (Alien) factory.getBean("alien");

        System.out.println(obj1.getAge());
        obj1.code();
    }
}