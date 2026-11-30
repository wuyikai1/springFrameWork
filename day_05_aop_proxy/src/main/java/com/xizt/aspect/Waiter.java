package com.xizt.aspect;

import org.springframework.stereotype.Component;

@Component
public class Waiter {

    public void showMenu(){
        System.out.println("请点菜");
    }

    public void pay(){
        System.out.println("请付款");
    }

}
