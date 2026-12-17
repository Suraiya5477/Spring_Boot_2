package com.example.firstproject;

// import org.springframework.beans.factory.support.DefaultListableBeanFactory;
// import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
// import org.springframework.core.io.FileSystemResource;

public class App {
    public static void main(String[] args) {
        // DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
        // XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader(factory);
        // reader.loadBeanDefinitions(new FileSystemResource("spring.xml"));


        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        Alien obj = (Alien) context.getBean("alien");
        obj.code();
    }
}