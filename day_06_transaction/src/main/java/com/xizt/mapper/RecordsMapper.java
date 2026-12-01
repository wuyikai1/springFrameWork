package com.xizt.mapper;

import com.xizt.entity.Records;
import org.apache.ibatis.annotations.Insert;
import org.springframework.stereotype.Repository;

@Repository
public interface RecordsMapper {

    @Insert("insert into records values(null,#{accno},#{category},#{money})")
    void insert(Records records);
}
