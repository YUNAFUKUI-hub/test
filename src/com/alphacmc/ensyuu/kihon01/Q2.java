package com.alphacmc.ensyuu.kihon01;

public class Q2 {
 public static void main(String[] args) {
 int[] scores = {95, 82, 68, 40};
 for (int i = 0; i < scores.length; i++) {
    String evaluation;

    if (scores[i] >= 90) {
        evaluation = "A";
    } else if (scores[i] >= 80) {
        evaluation = "B";
    } else if (scores[i] >= 70) {
        evaluation = "C";
    } else if (scores[i] >= 60) {
        evaluation = "D";
    } else {
        evaluation = "F";
    }

    System.out.println("点数" + scores[i] + "→評価=" + evaluation);
 }
 }
 }

