package com.alphacmc.ensyuu.kihon01;

public class Q3 {
 public static void main(String[] args) {
 int[] scores = {72, 85, 60, 95, 48};
 int sum = 0;
 for (int i = 0; i < scores.length; i++) {
    sum += scores[i];
 }

 double avg = (double) sum / scores.length;
 System.out.println("合計:" + sum);
 System.out.println("平均:" + avg);
 System.out.println("最大:" + getMax(scores));
 System.out.println("最小:" + getMin(scores));
 }

  public static int getMax(int[] scores) {
    int max = scores[0];

    for (int i = 0; i < scores.length; i++) {
        if (scores[i] > max) {
            max = scores[i];
        }
    }

    return max;
}
public static int getMin(int[] scores) {
    int min = scores[0];

    for (int i = 0; i < scores.length; i++) {
        if (scores[i] < min) {
            min = scores[i];
        }
    }

    return min;
}

 }
