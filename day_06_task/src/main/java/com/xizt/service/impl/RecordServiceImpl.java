package com.xizt.service.impl;

import com.xizt.entity.Record;
import com.xizt.mapper.RecordMapper;
import com.xizt.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RecordServiceImpl implements RecordService {

    @Autowired
    private RecordMapper recordMapper;
    @Override
    public void addRecord(Record record) {
        recordMapper.addRecord(record);
    }
}
