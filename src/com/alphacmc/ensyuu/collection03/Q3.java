package com.alphacmc.ensyuu.collection03;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.IntSummaryStatistics;

// ここから問題文の入力コピペ
class ScoreRecord {
    private String studentName;
    private String subject;
    private int midtermScore;
    private int finalScore;

    public ScoreRecord(String studentName, String subject, int midtermScore, int finalScore) {
        this.studentName = studentName;
        this.subject = subject;
        this.midtermScore = midtermScore;
        this.finalScore = finalScore;
    }
    public String getStudentName() { return studentName; }
    public String getSubject() { return subject; }
    public int getMidtermScore() { return midtermScore; }
    public int getFinalScore() { return finalScore; }
}


// ここまで

public class Q3 {
    public static void main(String[] args) {

        // 問題文のリスト
    List<ScoreRecord> records = Arrays.asList(
    new ScoreRecord("田中", "数学", 70, 85),
    new ScoreRecord("田中", "英語", 80, 75),
    new ScoreRecord("佐藤", "数学", 60, 78),
    new ScoreRecord("佐藤", "英語", 90, 92),
    new ScoreRecord("山田", "数学", 88, 80),
    new ScoreRecord("山田", "英語", 65, 70)
);
        //ここまで

        // 学生別総合成績（期末テストの合計点）
        Map<String, Integer> subjectTotals = records.stream()
            .collect(Collectors.groupingBy(
                ScoreRecord::getStudentName,
                Collectors.summingInt(record ->
                     record.getFinalScore())
            ));

        System.out.println("学生別総合成績（期末合計）:");
        subjectTotals.forEach((studentName, total) ->
            System.out.println(studentName + ": " + total + "点")
        );

        // 科目別成績分布（期末テストの件数・平均・最高・最低点）
        Map<String, IntSummaryStatistics> subjectStats = records.stream()
    .collect(Collectors.groupingBy(
        ScoreRecord::getSubject,
        Collectors.summarizingInt(ScoreRecord::getFinalScore)
    ));

    subjectStats.forEach((subject, stats) ->
    System.out.println(
        subject
        + ": 件数=" + stats.getCount()
        + "件, 平均=" + stats.getAverage()
        + "点, 最高=" + stats.getMax()
        + "点, 最低=" + stats.getMin()
        + "点"
    )
);

        // 成績向上者の特定（中間テストの合計点より期末テストの合計点が上がった学生）
        // 学生ごとの中間テスト合計点
Map<String, Integer> midtermTotals = records.stream()
    .collect(Collectors.groupingBy(
        ScoreRecord::getStudentName,
        Collectors.summingInt(ScoreRecord::getMidtermScore)
    ));

// 学生ごとの期末テスト合計点
Map<String, Integer> finalTotals = records.stream()
    .collect(Collectors.groupingBy(
        ScoreRecord::getStudentName,
        Collectors.summingInt(ScoreRecord::getFinalScore)
    ));

// 成績向上者の特定
System.out.println("成績向上者:");

midtermTotals.forEach((student, midtermTotal) -> {
    int finalTotal = finalTotals.get(student);

    if (finalTotal > midtermTotal) {
        System.out.println(
            student + ": 中間=" + midtermTotal
            + "点, 期末=" + finalTotal + "点"
        );
    }
});
    }
}
