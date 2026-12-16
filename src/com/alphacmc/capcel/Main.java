package com.alphacmc.capcel;

public class Main {
 public static void main(String[] args) {
 // (以下の内容をJavaで記述していく)
 // 勇者よ、この仮想世界に生まれよ!
 // お化けキノコよ、この仮想世界に生まれよ!
 // 勇者よ、戦え!
 // お化けキノコよ、逃げろ!

 // 1.勇者を生成
 Hero h = new Hero();

 // 2.フィールドに初期値をセット
 h.setName("ミナト");
 h.setHp(100);
 System.out.println("勇者" + h.getName() + "を生み出しました!");

 // 3.魔法使いと杖を用意
 Wizard w = new Wizard();
 Wand wand = new Wand();
 wand.setname("魔法の杖");
 wand.setPower(2.0);
 w.setWand(wand);

 // 4.勇者を回復
 w.heal(h);
 System.out.println(h.getName() + "の現在のHP: " + h.getHp());

 }
}


