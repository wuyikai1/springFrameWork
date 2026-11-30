package com.xizt.entity;

public class GaoCuiL implements PlatForm{
    @Override
    public void fight(Pig pig) {
        System.out.println("高翠兰大惊失色：别过来，我要打你");
    }

    @Override
    public void catchPig(Pig pig) {
        System.out.println("高翠兰抓住了猪八戒");
    }
}
