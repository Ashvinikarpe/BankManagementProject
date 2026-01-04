package com.bank.main;

import java.util.Scanner;
import com.bank.dto.CreateAccountRequest;
import com.bank.model.Customer;
import com.bank.model.Transaction;
import com.bank.service.AccountService;
import com.bank.service.AccountServiceImpl;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountService service = new AccountServiceImpl();

        while (true) {

            System.out.println("\n====== PROFESSIONAL BANK SYSTEM ======");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Update Email");
            System.out.println("6. Delete Account");
            System.out.println("7. View Transactions");
            System.out.println("8. Exit");
            System.out.print("Choose: ");

            int ch = sc.nextInt();
            sc.nextLine();

            try {
                switch (ch) {
                case 1:
                    CreateAccountRequest req = new CreateAccountRequest();
                    System.out.print("Name: "); req.name = sc.nextLine();
                    System.out.print("Phone: "); req.phone = sc.nextLine();
                    System.out.print("Email: "); req.email = sc.nextLine();
                    System.out.print("Initial Balance: "); req.initialBalance = sc.nextDouble();
                    sc.nextLine();
                    Customer c = service.createAccount(req);
                    System.out.println("Account Created Successfully!");
                    System.out.println(c);
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    System.out.println(service.getAccount(sc.nextLine()));
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    String acc1 = sc.nextLine();
                    System.out.print("Amount: ");
                    service.deposit(acc1, sc.nextDouble());
                    sc.nextLine();
                    System.out.println("Deposit Successful!");
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    String acc2 = sc.nextLine();
                    System.out.print("Amount: ");
                    service.withdraw(acc2, sc.nextDouble());
                    sc.nextLine();
                    System.out.println("Withdraw Successful!");
                    break;

                case 5:
                    System.out.print("Account Number: ");
                    String acc3 = sc.nextLine();
                    System.out.print("New Email: ");
                    String email = sc.nextLine();
                    service.updateEmail(acc3, email);
                    System.out.println("Email Updated Successfully!");
                    break;

                case 6:
                    System.out.print("Account Number: ");
                    service.deleteAccount(sc.nextLine());
                    System.out.println("Account Deleted!");
                    break;

                case 7:
                    System.out.print("Account Number: ");
                    String acc4 = sc.nextLine();
                    Customer cust = service.getAccount(acc4);
                    System.out.println("Transaction History:");
                    for (Transaction t : cust.getTransactions()) {
                        System.out.println(t);
                    }
                    break;

                case 8:
                    System.out.println("Exiting... Thank You!");
                    System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
