package com.xizt.service;

import com.xizt.entity.Student;

import java.util.List;

public interface StudentService {
    void save(Student student);
    List<Student> select();
}
