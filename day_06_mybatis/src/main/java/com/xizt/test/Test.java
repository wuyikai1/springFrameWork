package com.xizt.test;

import com.xizt.entity.Student;
import com.xizt.mapper.StudentMapper;
import com.xizt.service.StudentService;
import com.xizt.service.impl.StudentServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        StudentService bean = ctx.getBean(StudentServiceImpl.class);
        Student student = new Student();
        student.setName("iijij");
        student.setAge(100);
        student.setGender("男");
        bean.save(student);
        List<Student> students = bean.select();
        for (Student student1 : students) {
            System.out.println(student1);
        }
    }
}
