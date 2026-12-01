package com.xizt.mapper;

import com.xizt.entity.Record;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Repository
public interface RecordMapper {

    @Insert("insert into record values (null,#{account},null,#{category},#{num})")
    void addRecord(Record record);


}
