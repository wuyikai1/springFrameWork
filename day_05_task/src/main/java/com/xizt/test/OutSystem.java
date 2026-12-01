package com.xizt.test;

import com.xizt.entity.User;
import com.xizt.entity.Waiter;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class OutSystem {
    public static void main(String[] args) throws IOException {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        User user = ctx.getBean(User.class);
        user.GoOut();

    }
}
