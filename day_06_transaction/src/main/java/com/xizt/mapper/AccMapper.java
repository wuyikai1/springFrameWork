package com.xizt.mapper;

import com.xizt.entity.Acc;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

@Repository
public interface AccMapper {

    @Update("update acc set money=money-#{money} where accno=#{accno}")
    void update(Acc acc);
}
