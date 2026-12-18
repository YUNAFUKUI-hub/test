package com.alphacmc.ensyuu.reigai01;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class TransactionException extends Exception {
    public TransactionException(String message, Throwable cause) {
        super(message, cause);
    }
}

class Account {
    public  String name;
    public double balance;

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (balance < amount) {
            double shortage = amount - balance;
            throw new InsufficientFundsException("残高不足です。不足額: " + shortage);
        }
        balance -= amount;
    }

    public void deposit(double amount) {
        if ("closed".equals(name)) {
            throw new IllegalStateException("振込先口座が閉鎖されています");
        }
        balance += amount;
    }
}

public class Q3 {

    public static void transfer(Account from, Account to, double amount)
            throws TransactionException {

        System.out.println("トランザクション開始: " + from.getName() + " → " + to.getName() + " (" + amount + "円)");
        boolean withdrawn = false;

        try {
            // 1. 出金処理
            try {
                from.withdraw(amount);
                withdrawn = true;
                System.out.println("  出金完了: " + from.getName() + " 残高 " + from.getBalance() + "円");
            } catch (InsufficientFundsException e) {
                throw new TransactionException("出金時にエラーが発生しました。トランザクションを中止します", e);
            }

            // 2. 入金処理（失敗時は出金をロールバック）
            try {
                to.deposit(amount);
                System.out.println("  入金完了: " + to.getName() + " 残高 " + to.getBalance() + "円");
            } catch (RuntimeException e) {
                if (withdrawn) {
                    from.deposit(amount);
                    System.out.println("  ロールバック: " + from.getName() + " の出金を取り消しました（残高 " + from.getBalance() + "円）");
                }
                throw new TransactionException("入金時にエラーが発生しました。トランザクションを中止します", e);
            }

        } finally {
            System.out.println("トランザクション終了処理（コネクション解放）: " + from.getName() + " → " + to.getName());
        }
    }

    public static void main(String[] args) {
        Account tanaka = new Account("tanaka", 10000);
        Account suzuki = new Account("suzuki", 5000);
        Account closed = new Account("closed", 0);

        executeTransfer(tanaka, suzuki, 3000);
        System.out.println();
        executeTransfer(tanaka, closed, 2000);
        System.out.println();
        executeTransfer(suzuki, tanaka, 100000);
    }

    private static void executeTransfer(Account from, Account to, double amount) {
        try {
            transfer(from, to, amount);
        } catch (TransactionException e) {
            String causeMessage = (e.getCause() != null) ? e.getCause().getMessage() : "";
            System.out.println("[失敗] " + e.getMessage() + " 原因: " + causeMessage);
        }
    }
}
