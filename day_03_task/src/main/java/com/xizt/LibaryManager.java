package com.xizt;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibaryManager {
    private String name;
    List<Student> students;
    Map<String,String> map = new HashMap<>();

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

    public Map<String, String> getMap() {
        return map;
    }

    public void setMap(Map<String, String> map) {
        this.map = map;
    }

    @Override
    public String toString() {
        return "LibaryManager{" +
                "name='" + name + '\'' +
                ", students=" + students +
                ", map=" + map +
                '}';
    }

    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("bean.xml");
        LibaryManager manager =(LibaryManager) ctx.getBean("libaryManager");
        List<Student> students = manager.getStudents();
        Map<String, String> map = manager.getMap();
        for (Student student : students) {
            String bookName = map.get(student.getCardType());
            System.out.println(student.getName() + "持有" + student.getCardType() + "获得" + bookName);
        }
    }
}
