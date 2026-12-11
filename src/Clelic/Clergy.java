package Clelic;

import java.util.Random;

public class Clergy {
    public String name;
    public int hp;
    public int 最大hp;
    public int mp;
    public int 最大mp;

    public void selfAid() {
        System.out.println(this.name + "は、セルフエイドを唱えた!");
        this.hp = this.最大hp;
        this.mp -= 5;
        System.out.println("HPが最大値まで回復した!");
    }

    public int pray(int sec) {
        System.out.println(this.name + "は、" + sec + "秒祈った！");
        int recover = new Random().nextInt(3) + sec;
        int recoverActual = Math.min(this.最大mp - this.mp, recover);
        this.mp += recoverActual;
        System.out.println("MPが" + recoverActual + "回復した！");
        return recoverActual;
    }
    }

