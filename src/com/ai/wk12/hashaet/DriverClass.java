package com.ai.wk12.hashaet;
		
import java.util.*;

public class DriverClass {
	
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Starting Balance: ");
        int balance = sc.nextInt();

        // HashSet of Accounts
        HashSet<Account> hashset = new HashSet<>();

        // Create account
        Account acc = new Account(accNo, balance);

        // Add to HashSet
        hashset.add(acc);

        // Try adding duplicate
        System.out.println("\nTrying to add duplicate account...");
        boolean added = hashset.add(new Account(accNo, balance));
        System.out.println("Duplicate added? " + added);

        int totalTransactions = 0;

        // === 5 CREDIT TRANSACTIONS ===
        System.out.println("\nEnter 5 credit transactions:");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Credit amount " + i + ": ");
            int amt = sc.nextInt();
            acc.credit(amt);
            totalTransactions++;
        }

        // === 3 DEBIT TRANSACTIONS ===
        System.out.println("\nEnter 3 debit transactions:");
        for (int i = 1; i <= 3; i++) {
            System.out.print("Debit amount " + i + ": ");
            int amt = sc.nextInt();
            acc.debit(amt);
            totalTransactions++;
        }

        // === SHOW RESULTS ===
        System.out.println("\n--- Account Summary ---");
        System.out.println("Total Transactions: " + totalTransactions);

        // Iterate using Iterator
        Iterator<Account> it = hashset.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // === EXIT OPTION ===
        System.out.println("\nType 'exit' to close the application.");
        String closeCmd = sc.next();

        if (closeCmd.equalsIgnoreCase("exit")) {
            System.out.println("Application closed.");
        }

        sc.close();
    }
}
