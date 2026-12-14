public class Construct {
    String name;
    int hp;

    public Construct(String name) {
        this.hp = 100;
        this.name = name;
    }

    public Construct() {
        this("ダミー");
        System.out.println("HP: " + this.hp + ", name: " + this.name);
    }

    public static void main(String[] args) {
        new Construct();
    }
}
