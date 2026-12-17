package com.example.firstproject;

// import org.springframework.beans.factory.support.DefaultListableBeanFactory;
// import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
// import org.springframework.core.io.FileSystemResource;

public class App {
    public static void main(String[] args)
    {
        ApplicationContext factory = new ClassPathXmlApplicationContext("spring.xml");

        Alien obj1 = (Alien) factory.getBean("alien");
     
        
        System.out.println(obj1.getAge());


       
    }
}