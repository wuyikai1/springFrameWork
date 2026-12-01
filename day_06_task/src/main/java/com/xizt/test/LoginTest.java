package com.xizt.test;

import com.xizt.entity.Account;
import com.xizt.service.impl.AccountServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LoginTest {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        AccountServiceImpl accountService = ctx.getBean(AccountServiceImpl.class);
        Account account = new Account();
        account.setAccount("1111");
        account.setPassword("123456");
        boolean b = accountService.login(account);
        if(b){
            System.out.println("登陆成功");
        }
        else{
            System.out.println("登陆失败");
        }
    }
}
