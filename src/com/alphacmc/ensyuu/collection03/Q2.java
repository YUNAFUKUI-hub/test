package com.alphacmc.ensyuu.collection03;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;



public class Q2 {
    public static void main(String[] args) {

        // 問題文のリスト
        List<String> accessLogs = Arrays.asList(
    "192.168.1.10,09:15,200",
    "192.168.1.11,09:42,200",
    "192.168.1.10,10:05,200",
    "192.168.1.12,10:21,404",
    "192.168.1.10,10:47,200",
    "192.168.1.11,11:03,500",
    "192.168.1.13,11:15,200",
    "192.168.1.10,11:30,200",
    "192.168.1.12,13:05,404",
    "192.168.1.11,13:42,200"
);
        //ここまで

 // IP別
Map<String, Long> ipCounts = accessLogs.stream()
    .collect(Collectors.groupingBy(
      line -> line.split(",")[0],//各アクセスログをカンマで分割して、IPアドレスを取得する
                Collectors.counting()
    ));

    System.out.println("IPアドレス別アクセス数:");
        ipCounts.forEach((ip, count) ->
            System.out.println(ip + ": " + count + "回")
        );

// 時間帯別
Map<String, Long> hourCounts = accessLogs.stream()
    .collect(Collectors.groupingBy(
        line -> line.split(",")[1].substring(0, 2) + "時台",
        TreeMap::new,
        Collectors.counting()
    ));

    System.out.println("時間帯別アクセス分布:");
        hourCounts.forEach((hour, count) ->
            System.out.println(hour + ": " + count + "件")
        );


// エラー抽出
List<String> errorLogs = accessLogs.stream()
            .filter(line -> Integer.parseInt//Integer.parseInt()は文字列をint型に変換
            (line.split(",")[2]) >= 400)//指定した条件に合うデータだけを取り出すメソッド
            .collect(Collectors.toList());

    System.out.println("エラーレスポンス:");
        errorLogs.forEach(System.out::println);
    }
}