package com.xzit.dao;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
//        UserDao userDao = (UserDao) ctx .getBean("userDao1");
//        System.out.println(userDao);
    }
}
