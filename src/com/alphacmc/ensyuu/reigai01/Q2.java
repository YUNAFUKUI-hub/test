package com.alphacmc.ensyuu.reigai01;
class MissingFieldException extends Exception {
    public MissingFieldException(String message) {
        super(message);
    }
}

class InvalidFormatException extends Exception {
    public InvalidFormatException(String message) {
        super(message);
    }

    public InvalidFormatException(String message, Throwable cause) {
        super(message, cause);//エラーが起きた理由と、エラーの原因をセットで保存する
    }
}

public class Q2 {

    public static void validateUser(String name, String email, String phone, String ageText)
            throws MissingFieldException, InvalidFormatException {

        // 1. 必須項目チェック（null / 空文字 / 空白のみ）
        if (name == null || name.trim()//空白を取り除く
                                      .isEmpty()) {
            throw new MissingFieldException("氏名が入力されていません");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("メールアドレスが入力されていません");
        }

        // 2. メールアドレスの簡易形式チェック（@ と . を含むか）
        if (!email.contains("@") || !email.contains(".")) {
            throw new InvalidFormatException("メールアドレスの形式が不正です: " + email);
        }

        // 3. 電話番号の形式チェック（数字-数字-数字）
        if (phone == null || !phone.matches("\\d+-\\d+-\\d+")) {
            throw new InvalidFormatException(
                "電話番号の形式が不正です（例: 090-1234-5678）: " + phone
            );
        }

        // 4. 年齢の数値変換（例外チェーン）と範囲チェック
        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            throw new InvalidFormatException("年齢は数値で入力してください: " + ageText, e);
        }

        if (age < 0 || age > 150) {
            throw new InvalidFormatException("年齢は0〜150の範囲で入力してください: " + age);
        }
    }

    public static void main(String[] args) {
        String[][] inputs = {
            {"田中太郎", "tanaka@example.com", "090-1234-5678", "25"},
            {"",         "test@example.com",   "090-1234-5678", "30"},
            {"鈴木一郎", "suzuki.example.com", "090-1234-5678", "40"},
            {"佐藤花子", "sato@example.com",   "09012345678",   "28"},
            {"山田次郎", "yamada@example.com", "090-1234-5678", "abc"}
        };

        for (String[] row : inputs) {
            String name = row[0];
            String email = row[1];
            String phone = row[2];
            String ageText = row[3];

            try {
                validateUser(name, email, phone, ageText);
                System.out.println("[OK] " + name + "さんの登録が完了しました");
            } catch (MissingFieldException | InvalidFormatException e) {
                System.out.println("[NG] " + e.getMessage());
            }
        }
    }
}
