package com.alphacmc.ensyuu.collection03;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

// ここから問題文の入力コピペ
class SalesRecord {
    private String productName;
    private String category;
    private int month;   // 月（4〜6）
    private int amount;  // 売上金額（円）

    public SalesRecord(String productName, String category, int month, int amount) {
        this.productName = productName;
        this.category = category;
        this.month = month;
        this.amount = amount;
    }

    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public int getMonth() { return month; }
    public int getAmount() { return amount; }
}

// ここまで

public class Q1 {
    public static void main(String[] args) {

        // 問題文のリスト
        List<SalesRecord> sales = Arrays.asList(
            new SalesRecord("ノートPC", "PC", 4, 800000),
            new SalesRecord("ノートPC", "PC", 5, 750000),
            new SalesRecord("ノートPC", "PC", 6, 900000),
            new SalesRecord("マウス", "周辺機器", 4, 30000),
            new SalesRecord("マウス", "周辺機器", 5, 28000),
            new SalesRecord("マウス", "周辺機器", 6, 35000),
            new SalesRecord("キーボード", "周辺機器", 4, 20000),
            new SalesRecord("キーボード", "周辺機器", 5, 22000),
            new SalesRecord("キーボード", "周辺機器", 6, 25000),
            new SalesRecord("USBメモリ", "消耗品", 4, 15000),
            new SalesRecord("USBメモリ", "消耗品", 5, 12000),
            new SalesRecord("USBメモリ", "消耗品", 6, 18000)
        );
        //ここまで

        // 1. 商品カテゴリ別の売上合計
        Map<String, Integer> categoryTotals = sales.stream()
            .collect(Collectors.groupingBy(//groupingBy() は、指定した条件でデータをグループ分けするメソッド
                SalesRecord::getCategory,//getter処理
                Collectors.summingInt(SalesRecord::getAmount)
            ));

        System.out.println("カテゴリ別売上合計:");
        categoryTotals.forEach((category, total) ->//forEach=Mapの各データに対して処理を実行するメソッド
            System.out.println(category + ": " + total + "円")
        );

        // 2. 商品ごとの合計金額で降順ソートし、売上上位3商品を抽出
        Map<String, Integer> productTotals = sales.stream()//salesデータをStreamに変換
            .collect(Collectors.groupingBy(
                SalesRecord::getProductName,
                Collectors.summingInt(SalesRecord::getAmount)
            ));

        List<Map.Entry<String, Integer>> top3Products = productTotals.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder()))
            .limit(3)
            .collect(Collectors.toList());

        System.out.println("売上上位3商品:");
        top3Products.forEach(entry ->
            System.out.println(entry.getKey() + ": " + entry.getValue() + "円")
        );

        // 3. 月別（4〜6月）売上推移（TreeMapを使って月順に並べる）
        Map<Integer, Integer> monthlyTotals = sales.stream()
            .collect(Collectors.groupingBy(
                SalesRecord::getMonth,
                TreeMap::new,
                Collectors.summingInt(SalesRecord::getAmount)
            ));

        System.out.println("月別売上推移:");
        monthlyTotals.forEach((month, total) ->
            System.out.println(month + "月: " + total + "円")
        );
    }
}
