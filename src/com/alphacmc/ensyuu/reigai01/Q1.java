//模範解答を見て解答

package com.alphacmc.ensyuu.reigai01;
import java.io.FileNotFoundException;//ファイルが見つからない場合の例外
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// 権限がない場合のカスタム例外
class PermissionDeniedException extends Exception {
    public PermissionDeniedException(String message) {
        super(message);//親クラスであるExceptionにエラーメッセージを渡す
    }
}

// データ形式が不正な場合のカスタム例外
class InvalidDataFormatException extends Exception {
    public InvalidDataFormatException(String message) {
        super(message);
    }
}

public class Q1 {

    // ファイル名 → 中身 の対応表（本当のファイルは使わず、擬似的なファイルシステムとして用意する）
    private static Map<String, String> fakeFileSystem = new HashMap<>();
    // アクセス権限がないことにするファイル名の一覧
    private static Set<String> noPermissionFiles = new HashSet<>();

    static {
        fakeFileSystem.put("sales_2024.txt", "100,200,300");    // 正常なデータ
        fakeFileSystem.put("secret_report.txt", "999,999,999"); // 権限なし
        fakeFileSystem.put("broken_data.txt", "100,abc,300");   // 不正フォーマット
        // "missing.txt" はfakeFileSystemに登録しない＝存在しないファイル

        noPermissionFiles.add("secret_report.txt");
    }

    // ファイルを開く処理をシミュレートするメソッド
    public static String readFile(String filename)
            throws FileNotFoundException, PermissionDeniedException, InvalidDataFormatException {

        if (!fakeFileSystem.containsKey(filename)) {
            throw new FileNotFoundException("ファイルが見つかりません: " + filename);
        }
        if (noPermissionFiles.contains(filename)) {
            throw new PermissionDeniedException("ファイルへのアクセス権限がありません: " + filename);
        }

        String content = fakeFileSystem.get(filename);
        for (String part : content.split(",")) {
            try {
                Integer.parseInt(part.trim());
            } catch (NumberFormatException e) {
                throw new InvalidDataFormatException(
                        "データ形式が不正です: " + filename + " の内容 \"" + content + "\"");
            }
        }
        return content;
    }

    public static void processFile(String filename) {
        try {
            String content = readFile(filename);
            System.out.println(filename + " の読み込みに成功しました。内容: " + content);

        } catch (FileNotFoundException e) {
            System.out.println("[エラー] " + e.getMessage());
        } catch (PermissionDeniedException e) {
            System.out.println("[エラー] " + e.getMessage());
        } catch (InvalidDataFormatException e) {
            System.out.println("[エラー] " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String[] filenames = {"sales_2024.txt", "missing.txt", "secret_report.txt", "broken_data.txt"};
        for (String filename : filenames) {
            processFile(filename);
        }
    }
}