package com.xizt.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class User {
    private String name;
    private BigDecimal money;
}
