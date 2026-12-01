package com.xizt.mapper;


import com.xizt.entity.Account;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountMapper {

    @Insert("insert into account values(null,#{account},#{password},#{coupon})")
    void insert(Account account);

    @Select("select * from account")
    List<Account> selectList();


    @Select("select * from account where account=#{account} and password=#{password}")
    Account getAccount(Account account);

    @Select("select * from account where account = #{account}")
    Account selectByAccountValue(String account);


    // 🌟 新增：全量更新（根据 id 更新）
    @Update("update account set account=#{account}, password=#{password}, coupon=#{coupon} where id=#{id}")
    void update(Account account);
}
