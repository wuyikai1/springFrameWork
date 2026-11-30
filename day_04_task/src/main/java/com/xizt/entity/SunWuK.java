package com.xizt.entity;

public class SunWuK implements PlatForm{

    private GaoCuiL gaoCuiL;

    public SunWuK() {
        this.gaoCuiL = new GaoCuiL();
    }

    @Override
    public void fight(Pig pig) {
        System.out.println("孙悟空摇身一变变成了高翠兰");
        gaoCuiL.fight(pig);
        System.out.println("[代理]孙悟空抡起金箍棒，与"
                + pig.getName() + "大战三百回合，猪八戒落荒而逃！");
    }

    @Override
    public void catchPig(Pig pig) {
        System.out.println("孙悟空摇身一变，变成高翠兰的模样……");
        gaoCuiL.catchPig(pig);
        System.out.println("【代理出手】孙悟空一把揪住"
                + pig.getName() + "的耳朵，把他按在地上动弹不得！");
    }
}
