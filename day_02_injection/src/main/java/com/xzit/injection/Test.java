package com.xzit.injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
//        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
//        TeacherService teacherService =(TeacherService) ctx.getBean("teacherService");
//        System.out.println(teacherService);
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean1.xml");
        Student student =(Student) ctx.getBean("student");
        System.out.println(student);

    }
}
