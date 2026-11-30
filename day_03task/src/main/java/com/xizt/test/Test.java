package com.xizt.test;

import com.xizt.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.sql.DataSource;
import java.security.PublicKey;
import java.sql.Connection;
import java.sql.SQLException;

public class Test {
    private UserService userService;

    @Autowired
    public Test(UserService userService) {
        this.userService = userService;
    }

    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        UserService userservice = (UserService) ctx.getBean(UserService.class);
        int reslult =  userservice.save();
        System.out.println(reslult);


    }
}
