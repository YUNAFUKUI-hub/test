package com.alphacmc.classes;

public class Account {
    String accountNumber;
    int balance;
     @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                '}';
    }
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    Account account = (Account) o;

    if (balance != account.balance) return false;
    return accountNumber != null ? accountNumber.equals(account.accountNumber) : account.accountNumber == null;
    
}
}
