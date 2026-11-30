package com.xizt.factoryBean;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;

import java.sql.Connection;

public class MyConnectionBean implements FactoryBean<Connection> {
    @Override
    public @Nullable Connection getObject() throws Exception {
        
        return null;
    }

    @Override
    public @Nullable Class<?> getObjectType() {
        return null;
    }

    @Override
    public boolean isSingleton() {
        return FactoryBean.super.isSingleton();
    }
}
