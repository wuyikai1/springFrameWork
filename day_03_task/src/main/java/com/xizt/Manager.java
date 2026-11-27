package com.xizt;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.naming.Name;
import java.util.ArrayList;
import java.util.List;

public class Manager {
    private String name;
    List<Student> students;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Manager{" +
                "name='" + name + '\'' +
                ", students=" + students +
                '}';
    }

    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        Manager manager =(Manager) ctx.getBean("manager");
        List<Student> students = manager.getStudents();
        List<Student> canInList = new ArrayList<>();
        for (Student student : students) {
            if(student.getGender().equals("男")){
                canInList.add(student);
            }
        }
        System.out.println(canInList);
    }
}
