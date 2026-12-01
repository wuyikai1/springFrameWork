package com.xizt.service.impl;


import com.xizt.entity.Account;
import com.xizt.entity.Record;
import com.xizt.mapper.RecordMapper;
import com.xizt.service.AccountService;
import com.xizt.service.ChongZhiService;
import com.xizt.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class ChongZhiServiceImpl implements ChongZhiService {
    @Autowired
    private AccountService accountService;
    @Autowired
    private RecordService recordService;


    @Override
//    @Transactional(timeout = 1)
    public void add(Account account, int money) {
        //更新记录
        String accountName = account.getAccount();
        Record record = new Record();
        record.setAccount(accountName).setNum(money).setCategory("充值").setUpdateTime(LocalDate.now());
        recordService.addRecord(record);
        //更新账户余额
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Account account1 = accountService.selectByAccountValue(accountName);
        account1.setCoupon(account1.getCoupon()+money);
        accountService.update(account1);

    }

    @Transactional
    @Override
    public void delete(Account account, int money) {
        //更新记录
        String accountName = account.getAccount();
        Record record = new Record();
        record.setAccount(accountName).setNum(money).setCategory("消费").setUpdateTime(LocalDate.now());
        recordService.addRecord(record);
        //更新账户余额

        Account account1 = accountService.selectByAccountValue(accountName);
        account1.setCoupon(account1.getCoupon()-money);
        accountService.update(account1);

    }
}
