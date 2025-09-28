package BankAccounts;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Example: create an account
        Account acc = new Account("A101", "Vishnu Priya", "9999999999", 5000);

        boolean running = true;
        while (running) {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Calculate Interest");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: " + acc.getBalance());
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    int dep = sc.nextInt();
                    acc.deposit(dep);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    int wit = sc.nextInt();
                    acc.withdrawal(wit);
                    break;
                case 4:
                    System.out.print("Enter annual interest rate (%): ");
                    int rate = sc.nextInt();
                    System.out.println("Monthly Interest: " + acc.interestCalculation(rate));
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using the Banking System!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        sc.close();
    }
}
