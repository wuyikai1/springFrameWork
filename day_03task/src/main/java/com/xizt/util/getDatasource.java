package com.xizt.util;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.sql.DataSource;

public class getDatasource {
    public static DataSource getDataSource(){
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        return (DataSource) ctx.getBean("datasource");
    }

}
