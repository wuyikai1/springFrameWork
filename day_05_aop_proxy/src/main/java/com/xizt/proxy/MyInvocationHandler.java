package com.xizt.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.time.LocalDate;

public class MyInvocationHandler implements InvocationHandler {
    Object o;

    public MyInvocationHandler(Object o) {
        this.o = o;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("开始监控系统");
        long t1 = System.currentTimeMillis();
        try {
            Thread.sleep((long) (Math.random()*2000));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Object o1 = method.invoke(o, args);
        System.out.println("结束监控系统");
        System.out.println("一共耗费了"+(System.currentTimeMillis()-t1)+"毫秒");
        //加日志处理
        System.out.println(LocalDate.now()+"访问系统");
        return o1;
    }
}
