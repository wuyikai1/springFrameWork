package com.xizt.test;

import com.xizt.entity.User;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        User user = ctx.getBean(User.class);
        System.out.println(user);
    }
}
