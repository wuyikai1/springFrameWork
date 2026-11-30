package com.xizt.entity;

public class TestAop {
    public static void main(String[] args) {
        Pig pig = new Pig();
        pig.setName("猪八戒");
        PlatForm platForm = new SunWuK();
        platForm.fight(pig);
        platForm.catchPig(pig);

    }
}
