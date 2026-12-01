package com.xizt.service;

import com.xizt.entity.Account;

public interface ChongZhiService {
    void add(Account account, int money);
    void delete(Account account, int money);
}
