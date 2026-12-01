package com.xizt.entity;

import org.springframework.stereotype.Component;

@Component
public class Waiter {
    public void order(){
        System.out.println("请看一下菜单");
    }

    public void pay(){
        System.out.println("请扫码支付");
    }

}
