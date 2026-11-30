package com.xizt.data;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.sql.Connection;
import java.sql.SQLException;

public class Test {
    public static void main(String[] args) throws SQLException {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        HikariDataSource datasource = (HikariDataSource) ctx.getBean("datasource");
        System.out.println(datasource);
        Connection connection = datasource.getConnection();
        System.out.println(connection);
    }
}
