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
        HashSet<Account> accountSet = new HashSet<>();

        // Create account object
        Account acc = new Account(accNo, balance);

        // Add to HashSet
        accountSet.add(acc);

        // Try adding duplicate
        System.out.println("\nTrying to add duplicate...");
        boolean added = accountSet.add(new Account(accNo, balance));
        System.out.println("Duplicate added? " + added);

        // Perform transactions
        System.out.println("\n--- Credit 5 times ---");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter credit amount " + i + ": ");
            acc.credit(sc.nextInt());
        }

        System.out.println("\n--- Debit 3 times ---");
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter debit amount " + i + ": ");
            acc.debit(sc.nextInt());
        }

        // Print account info
        System.out.println("\n--- Account Summary ---");
        for (Account a : accountSet) {
            System.out.println(a);
        }
        System.out.println("\nType 'exit' to close the application.");
        String closeCmd = sc.next();

        if (closeCmd.equalsIgnoreCase("exit")) {
            System.out.println("Application closed.");
        }

        sc.close();
    }
}




