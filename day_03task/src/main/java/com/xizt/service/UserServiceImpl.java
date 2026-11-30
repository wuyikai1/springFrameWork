package com.xizt.service;

import com.xizt.dao.UserDao;
import com.xizt.entity.Team;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{
    private UserDao userDao;
    @Autowired
    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public int save() {
        Team team = new Team();
        team.setTid(3);
        team.setTname("sww");
        return userDao.save(team);
    }

    @Override
    public void delete() {
        userDao.delete();
    }
}
