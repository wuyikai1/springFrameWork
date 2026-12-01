package com.xizt.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class Record {
    private Integer id;
    private String account;
    private LocalDate updateTime; // 对应 datetime
    private String category; // "充值" 或 "消费"
    private Integer num;
}
