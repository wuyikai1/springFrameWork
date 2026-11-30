package com.xzit.dao;

public class Boy {
    private String age;
    private String name;

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Boy{" +
                "age='" + age + '\'' +
                ", name='" + name + '\'' +
                '}';
    }

    public Boy() {
        System.out.println("111");
    }
}
