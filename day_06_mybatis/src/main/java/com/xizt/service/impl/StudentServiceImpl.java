package com.xizt.service.impl;

import com.xizt.entity.Student;
import com.xizt.mapper.StudentMapper;
import com.xizt.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public void save(Student student) {
        studentMapper.save(student);
    }

    @Override
    public List<Student> select() {
        return studentMapper.select();
    }
}
