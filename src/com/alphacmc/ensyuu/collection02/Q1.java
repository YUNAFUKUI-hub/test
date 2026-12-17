package com.alphacmc.ensyuu.collection02;
import java.util.*;

 public class Q1 {
 public static void main(String[] args) {
 
Map<String, List<Integer>> scores = new LinkedHashMap<>();
scores.put("田中", Arrays.asList(80, 90, 70));
scores.put("佐藤", Arrays.asList(90, 85, 95));
scores.put("鈴木", Arrays.asList(60, 70, 65));

for (String name : scores.keySet()) {

    List<Integer> list = scores.get(name);
 int sum = 0;
    for (int i = 0; i < list.size(); i++) {
        sum += list.get(i);
    }
    double avg = (double) sum / list.size();

    System.out.println(name + "さんの成績: " + list
            + " 平均: " + avg + "点");
 }
 }
}
