package com.xizt;

import com.xizt.proxy.MyInvocationHandler;
import com.xizt.proxy.ProxytUtil;

import java.lang.reflect.InvocationHandler;

public class Test {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();
        UserService proxyService = (UserService) ProxytUtil.getProxy(userService,new MyInvocationHandler(userService));
        proxyService.save();
        proxyService.delete();
        AccountService accountService = new AccountServiceImpl();
        AccountService proxy = (AccountService) ProxytUtil.getProxy(accountService, new MyInvocationHandler(accountService));
        proxy.save();;
        proxy.pay();
    }
}
