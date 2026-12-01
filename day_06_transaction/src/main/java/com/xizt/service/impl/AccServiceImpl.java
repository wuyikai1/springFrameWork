package com.xizt.service.impl;

import com.xizt.entity.Acc;
import com.xizt.entity.Records;
import com.xizt.mapper.AccMapper;
import com.xizt.mapper.RecordsMapper;
import com.xizt.service.AccService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class AccServiceImpl implements AccService {
    @Autowired
    private AccMapper accMapper;

    @Autowired
    private RecordsMapper recordsMapper;
    @Override
    @Transactional
    public void doPay(int money) {
        Records records = new Records();
        records.setAccno("123456").setCategory("支出").setMoney(money);
        recordsMapper.insert(records);
        System.out.println("执行交易记录处理");
        int i =10/0;
        Acc acc = new Acc();
        acc.setAccno("123456").setMoney(money);
        accMapper.update(acc);
        System.out.println("执行用户余额处理");
    }
}
