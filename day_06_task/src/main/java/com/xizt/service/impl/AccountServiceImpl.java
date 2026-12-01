package com.xizt.service.impl;

import com.xizt.entity.Account;
import com.xizt.mapper.AccountMapper;
import com.xizt.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
     @Autowired
     private AccountMapper accountMapper;
     public void addAcc(Account account){
         accountMapper.insert(account);
     }

     public List<Account> listAll(){
         List<Account> accounts = accountMapper.selectList();
         return accounts;
     }
     public boolean login(Account accountQuery){
         Account account= accountMapper.getAccount(accountQuery);
         if(account!=null){
             return true;
         }
         return false;
     }

    @Override
    public Account selectByAccountValue(String account) {
        return accountMapper.selectByAccountValue(account);
    }

    @Override
    public void update(Account account) {
        accountMapper.update(account);
    }

}
