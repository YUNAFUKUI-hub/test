package com.alphacmc.keisyou;
public class PoisonMatango extends Matango {
    int poisonCount = 5;

 public static void main(String[] args) {
     PoisonMatango matango = new PoisonMatango('A');
     Hero hero = new Hero();
     hero.hp = 100;
     matango.attack(hero);
     System.out.println("勇者のHP: " + hero.hp);
 }

 public PoisonMatango(char suffix) {
 super(suffix);
 }
 
 

 
public void attack(Hero h) {

 super.attack(h);

 if (this.poisonCount > 0) {
     System.out.println("さらに毒の胞子をばらまいた!");
     int damage = h.hp / 5;
     h.hp -= damage;
     System.out.println(damage + "ポイントのダメージをあたえた!");
     this.poisonCount--;
 }
 }
}