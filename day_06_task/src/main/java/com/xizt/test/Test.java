package com.xizt.test;

import com.xizt.entity.Account;
import com.xizt.service.impl.AccountServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        AccountServiceImpl service = ctx.getBean(AccountServiceImpl.class);
        Account account = new Account();
        account.setAccount("1111").setPassword("123456").setCoupon(500);
        service.addAcc(account);
    }
}
