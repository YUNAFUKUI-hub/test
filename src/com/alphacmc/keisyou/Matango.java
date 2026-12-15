package com.alphacmc.keisyou;

public class Matango {

 int hp = 50;
 char suffix;
 public Matango(char suffix) {
 this.suffix = suffix;
 }
 public void attack(Hero h) {
 System.out.println("キノコ" + this.suffix + "の攻撃");
 System.out.println("10のダメージ");
 h.hp -= 10;
 }

 public static void main(String[] args) {
 new Matango('A').demoAttack();
 }

 private void demoAttack() {
 Hero hero = new Hero();
 hero.hp = 100;
 this.attack(hero);
 System.out.println("勇者のHP: " + hero.hp);
 }
 }
