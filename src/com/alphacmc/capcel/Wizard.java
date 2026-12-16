package com.alphacmc.capcel;

public class Wizard {
    private int hp;
    private int mp;
    private String name;
    private Wand wand;

    public Wizard() {
        this.hp = 100;
        this.mp = 50;
        this.name = "アーロン";
    }

    public void heal(Hero h) {
        int basePoint = 10; // 基本回復ポイント
        int recovPoint = // 伺による増幅
            (int)(basePoint * this.wand.getPower());
        h.setHp(h.getHp() + recovPoint); // 勇者のHPを回復する
        System.out.println
            (this.name + "が" +h.getName() + "のHPを" + recovPoint + "回復した!");
    }


public Wand getWand() {
    return this.wand;
}

public void setWand(Wand wand) {
    this.wand = wand;
}

    public int getHp() {
        return this.hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMp() {
        return this.mp;
    }
}