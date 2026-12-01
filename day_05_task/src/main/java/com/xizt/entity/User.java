package com.xizt.entity;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Data
@Component
public class User {

    @Value("zhangsan")
    private String name;
    @Value("neimeng")
    private String start;
    @Value("shanghai")
    private String destination;
    private LocalDate date;

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", start='" + start + '\'' +
                ", destination='" + destination + '\'' +
                ", date=" + date +
                '}';
    }

    public void GoOut(){
        System.out.println("您好，" + name +
                "，欢迎您乘坐从" + start +
                "地到" + destination + "地航班");
    }

}
