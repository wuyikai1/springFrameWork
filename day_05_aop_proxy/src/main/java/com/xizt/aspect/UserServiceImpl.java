package com.xizt.aspect;


import org.springframework.stereotype.Component;

@Component
public class UserServiceImpl implements UserService{
    @Override
    public boolean login(String name, String password) {
        if(name.equals("scott") && password.equals("123")){
            return true;
        }
        return false;
    }
}
