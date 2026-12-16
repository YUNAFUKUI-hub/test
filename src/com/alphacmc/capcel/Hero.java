package com.alphacmc.capcel;

public class Hero {
 private String name;
 private int hp;
 public void attack() { System.out.println(this.name + "の攻撃!");}
 
    public void setHp(int hp) {
        this.hp = hp;
    }
    public int getHp() {
        return this.hp;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
}


