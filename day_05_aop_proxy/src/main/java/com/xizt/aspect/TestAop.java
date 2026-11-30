package com.xizt.aspect;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestAop {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        Waiter waiter = ctx.getBean(Waiter.class);
        waiter.showMenu();
        waiter.pay();
    }
}
