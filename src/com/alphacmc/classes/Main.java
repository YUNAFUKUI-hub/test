package com.alphacmc.classes;

public class Main {
    public static void main(String[] args) {

        Account a1 = new Account();
        a1.accountNumber = "4649";
        a1.balance = 1592;

        Account a2 = new Account();
        a2.accountNumber = "4649";
        a2.balance = 1592;

        // Accountの情報を表示
        System.out.println(a1);

        // 2つのAccountを比較
        System.out.println(a1.equals(a2));
    }
}