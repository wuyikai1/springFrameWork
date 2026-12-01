package com.xizt.mapper;

import com.xizt.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface StudentMapper {
    void save(Student student);
    List<Student> select();
}
