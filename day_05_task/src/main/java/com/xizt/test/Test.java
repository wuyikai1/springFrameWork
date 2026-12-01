package com.xizt.test;

import com.xizt.entity.Seller;
import com.xizt.entity.Waiter;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        Waiter waiter = ctx.getBean(Waiter.class);
        Seller seller = ctx.getBean(Seller.class);
        seller.select();
        seller.pay();
        waiter.order();
        waiter.pay();
    }
}
