package com.xizt.entity;

import org.springframework.stereotype.Component;

@Component
public class Seller {
    public void select(){
        System.out.println("请问您要购买什么商品");
    }

    public void pay(){
        System.out.println("请扫码支付");
    }
}
