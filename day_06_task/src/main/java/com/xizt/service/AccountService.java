package com.xizt.service;

import com.xizt.entity.Account;

public interface AccountService {
    void addAcc(Account account);
    boolean login(Account accountQuery);
    Account selectByAccountValue(String account);
    void update(Account account);
}
