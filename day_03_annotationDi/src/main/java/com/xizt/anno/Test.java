package com.xizt.anno;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("bean_annotation.xml");
        Student student =(Student) context.getBean(Student.class);
        System.out.println(student);
//        Teacher teacher =(Teacher) context.getBean(Teacher.class);
//        System.out.println(teacher);
    }
}
