package com.alphacmc.capcel;

public class Wand {
    private String name; // 伺の名前
    private double power; // 伺の魔力
    public String getname() { return this.name; }
    public void setname(String name) {
        if (name == null || name.length() <3) {
            throw new IllegalArgumentException("杖の名前は3文字以上である必要があります。");
        }
    }
    public double getPower() { return this.power; }
    public void setPower(double power) {
        if (power < 0.5 || power > 100.0) {
            throw new IllegalArgumentException("杖の魔力は0.5から100.0の範囲である必要があります。");
        }
        this.power = power;
    }
}