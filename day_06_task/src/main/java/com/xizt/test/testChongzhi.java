package com.xizt.test;

import com.xizt.entity.Account;
import com.xizt.service.ChongZhiService;
import com.xizt.service.impl.AccountServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Service;

public class testChongzhi {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        ChongZhiService service = ctx.getBean(ChongZhiService.class);
        Account account = new Account();
        account.setAccount("1111");
        service.add(account,500);
//        service.delete(account,300);
    }

}
