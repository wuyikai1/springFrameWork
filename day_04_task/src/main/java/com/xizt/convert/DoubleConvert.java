package com.xizt.convert;

import org.jspecify.annotations.Nullable;
import org.springframework.core.convert.converter.Converter;

import java.math.BigDecimal;

public class DoubleConvert implements Converter<Double, BigDecimal> {
    @Override
    public BigDecimal convert(Double source) {
        return BigDecimal.valueOf(source);
    }

    @Override
    public <U> Converter<Double, @Nullable U> andThen(Converter<? super BigDecimal, ? extends @Nullable U> after) {
        return Converter.super.andThen(after);
    }
}
