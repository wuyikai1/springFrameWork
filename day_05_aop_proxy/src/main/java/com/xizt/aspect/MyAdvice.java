package com.xizt.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class MyAdvice {

    @Before(value = "execution(public * com.xizt.aspect.*.showMenu(..))")
    public void doBefore(){
        System.out.println("欢迎光临本餐厅");
        System.out.println("很高兴为您服务");
        System.out.println("--------------");
    }

    @After(value = "execution(public * com.xizt.aspect.*.pay(..))")
    public void doAfter(){
        System.out.println("--------------");
        System.out.println("请慢走");
    }

    @AfterReturning(value = "execution(* login(..))",returning = "result")
    public void log(JoinPoint joinPoint, Object result){
        Object[] args = joinPoint.getArgs();
        String name = null;
        if(args!=null){
           name = (String) args[0];
        }
        boolean b = (boolean) result;
        if(b){
            System.out.println("登陆成功"+name+"访问时间" + LocalDateTime.now());
        }
        else{
            System.out.println("登陆失败");
        }
    }

}
