package com.alphacmc.ensyuu.collection02;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q3 {
    public static void main(String[] args) {
        List<String> students = Arrays.asList(
            "田中", "佐藤", "鈴木", "高橋", "伊藤", "渡辺", "山本"
        );
        int groupSize = 3;

        printGroups(students, groupSize);
    }

    public static void printGroups(List<String> students, int groupSize) {
        
        int groupNumber = 1;

        for (int i = 0; i < students.size(); i += groupSize) {
            List<String> group = new ArrayList<>();

            for (int j = i; j < i + groupSize && j < students.size(); j++) {
                group.add(students.get(j));
            }

            System.out.println("グループ" + groupNumber + ": " + group);
            groupNumber++;
        }
    }
}
