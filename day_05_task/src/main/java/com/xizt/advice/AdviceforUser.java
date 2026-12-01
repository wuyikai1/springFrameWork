package com.xizt.advice;

import com.xizt.entity.User;
import com.xizt.test.OutSystem;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

@Component
@Aspect
public class AdviceforUser {

    @Around(value = "execution(* com.xizt.entity.User.GoOut(..))")
    public Object around(ProceedingJoinPoint joinPoint) throws IOException {
        User target = (User) joinPoint.getTarget();
        String name = target.getName();
        String start = target.getStart();
        String destination = target.getDestination();
        Properties properties = new Properties();
        InputStream inputStream = OutSystem.class.getClassLoader().getResourceAsStream("area.properties");
        properties.load(inputStream);
        List<String> areaList = new ArrayList<>();
        for (String key : properties.stringPropertyNames()) {
            areaList.add(properties.getProperty(key));
        }
        if (areaList.contains(start)) {
            System.out.println("出行失败！出发地 " + start + " 属于高风险地区！");
            return null;
        }
        if (areaList.contains(destination)) {
            System.out.println("目的地属于高风险地区，生成日志！");

            System.out.println("========== 出行日志 ==========");
            System.out.println("用户姓名：" + name);
            System.out.println("出发地：" + start);
            System.out.println("目的地：" + destination);
        }
        try {
            joinPoint.proceed();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return target;
    }

}
