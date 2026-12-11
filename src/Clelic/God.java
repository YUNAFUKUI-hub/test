package Clelic;

public class God {
    public static void main(String[] args) {
        Clergy c = new Clergy();

        c.name = "ミナト";
        c.hp = 50;
        c.最大hp = 50;
        c.mp = 10;
        c.最大mp = 10;

        System.out.println("聖職者" + c.name + "を生み出しました!");

        c.selfAid();
        c.pray(3);
    }
}
