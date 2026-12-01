package com.xizt.advice;


import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;

@Component
@Aspect
public class Advice {

    @Before(value = "execution(* com.xizt.entity.Seller.select())")
    public void doBefore() {
        System.out.println("您好，欢迎光临");
    }

    @After(value = "execution(* com.xizt.entity.Seller.pay())")
    public void doAfter(){
        System.out.println("慢走，欢迎再来！");
    }

    @Before(value = "execution(* com.xizt.entity.Waiter.order())")
    public void doBefore2() {
        System.out.println("您好，欢迎光临");
    }

    @After(value = "execution(* com.xizt.entity.Waiter.pay())")
    public void doAfter2(){
        System.out.println("请带好您的随身物品，慢走，欢迎再来");
    }
}
