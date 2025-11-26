package com.ai.wk12.hashaet;
	
import java.util.HashSet;
import java.util.Objects;

public class Account {

    private int balance;
    private String accNo;

    // HashSet to store transaction values (credits + debits)
HashSet<Integer> transactions = new HashSet<>();

public Account(String accNo, int balance) {
    this.accNo = accNo;
    this.balance = balance;
}

// Method to credit
public void credit(int amount) {
    balance += amount;
    transactions.add(amount);
}

// Method to debit
public void debit(int amount) {
    if (amount <= balance) {
        balance -= amount;
        transactions.add(-amount);
    } else {
        System.out.println("Insufficient funds!");
    }
}

public int getBalance() { return balance; }
public String getAccNo() { return accNo; }

@Override
public String toString() {
    return "Account Number: " + accNo + ", Final Balance: " + balance;
}

// Required to prevent duplicate accounts in HashSet
    @Override
    public int hashCode() {
        return Objects.hash(accNo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Account)) return false;
        Account other = (Account) obj;
        return this.accNo.equals(other.accNo);
    }
}

