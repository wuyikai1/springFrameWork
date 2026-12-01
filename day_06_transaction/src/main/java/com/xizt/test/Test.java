package com.xizt.test;

import com.xizt.service.AccService;
import com.xizt.service.impl.AccServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        AccService accService = ctx.getBean(AccService.class);
        accService.doPay(500);
    }
}
