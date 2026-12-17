package com.alphacmc.ensyuu.collection02;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

public class Q2 {
    public static void main(String[] args) {
     List<String> words = Arrays.asList(
    "Java", "は", "楽しい", "言語", "です", "Java", "の", "学習", "は", "楽しい"
);
        LinkedHashMap<String, Integer> wordCount = new LinkedHashMap<>();
        for (String s : words) {
            wordCount.put(s, wordCount.getOrDefault(s, 0) + 1);
        }
       for (String key : wordCount.keySet()) {
    System.out.println(key + "：" + wordCount.get(key));
}
System.out.println("単語の種類数：" + wordCount.size());
    }
}