
public class Bunki {
  public static void main(String[] args) {
    int isHungry = 1;
    String food = "パンケーキ";
      // 何をする？
      System.out.print("こんにちは");
      if (isHungry == 0) {
        System.out.print("お腹がいっぱいです");
      } else {
        System.out.print("はらぺこです");
        System.out.print(food + "を食べます");
      }
      System.out.print("ごちそうさまでした");
    }
  }