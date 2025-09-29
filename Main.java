package Account_Management;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Account Management System");
        Scanner scanner = new Scanner(System.in);
        List<Account> accounts = new ArrayList<>();

        while (true) {
            try {
                System.out.println("Account management menu: 1. Create Account");
                System.out.println("                         2. Deposit");
                System.out.println("                         3. Withdraw");
                System.out.println("                         4. View Transaction History");
                System.out.println("                         5. View Account Details");
                System.out.println("                         6. View all Accounts details");
                System.out.println("                         7. Exit");
                System.out.print("Select an option (1-5): ");
                int option = 0;
                try {
                    option = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number between 1 and 5.");
                    continue;
                }
                switch (option) {
                    case 1:
                        System.out.println("Create Account selected");
                        Account newAccount = createAccount(scanner);
                        accounts.add(newAccount);
                        System.out.println("Account created successfully with account number : " + newAccount.getAccountNumber());
                        break;
                    case 2:
                        System.out.println("Deposit selected");
                        System.out.print("Enter account number: ");
                        int accNo = Integer.parseInt(scanner.nextLine());
                        Account account = null;
                        for (Account acc : accounts) {
                            if (acc.getAccountNumber() == accNo) {
                                account = acc;
                            }
                        }

                        if (account == null) {
                            System.out.println("Account not found.");
                            break;
                        } else {
                            System.out.println("Account found: " + account.getUsername());
                            System.out.print("Enter amount to deposit: ");
                            double amount = Double.parseDouble(scanner.nextLine());
                            account.setBalance(account.getBalance() + amount);
                            account.getTransactionHistory().add(new Transaction("deposit", amount));
                            System.out.println("Deposit successful. New balance: " + account.getBalance());
                        }

                        break;
                    case 3:
                        System.out.println("Withdraw selected");
                        System.out.print("Enter account number: ");
                        int accNoW = Integer.parseInt(scanner.nextLine());
                        Account accountW = accounts.stream()
                                .filter(acc -> acc.getAccountNumber() == accNoW)
                                .findFirst()
                                .orElse(null);

                        if (accountW == null) {
                            System.out.println("Account not found.");
                            break;
                        } else {
                            System.out.println("Account found: " + accountW.getUsername());
                            System.out.print("Enter password: ");
                            String password = scanner.nextLine();
                            if (!accountW.getPassword().equals(password)) {
                                System.out.println("Invalid password.");
                                break;
                            }
                            System.out.print("Enter amount to withdraw: ");
                            double amount = Double.parseDouble(scanner.nextLine());
                            if (amount > accountW.getBalance()) {
                                System.out.println("Insufficient balance. Current balance: " + accountW.getBalance());
                            } else {
                                accountW.setBalance(accountW.getBalance() - amount);
                                accountW.getTransactionHistory().add(new Transaction("withdraw", amount));
                                System.out.println("Withdrawal successful. New balance: " + accountW.getBalance());
                            }
                        }
                        break;
                    case 4:
                        System.out.println("View Transaction History selected");
                        System.out.print("Enter account number: ");
                        int accNoT = Integer.parseInt(scanner.nextLine());
                        Account accountT = accounts.stream()
                                .filter(acc -> acc.getAccountNumber() == accNoT)
                                .findFirst()
                                .orElse(null);

                        if (accountT == null) {
                            System.out.println("Account not found.");
                        } else {
                            System.out.print("Enter password: ");
                            String password = scanner.nextLine();
                            if (!accountT.getPassword().equals(password)) {
                                System.out.println("Invalid password.");
                                break;
                            }
                            System.out.println("Transaction history for account " + accNoT + " : ");
                            for (Transaction tx : accountT.getTransactionHistory()) {
                                System.out.println(tx);
                            }
                        }
                        break;
                    case 5:
                        System.out.println("View Account Details selected");
                        System.out.print("Enter account number: ");
                        int accNoD = Integer.parseInt(scanner.nextLine());
                        Account accountD = accounts.stream()
                                .filter(acc -> acc.getAccountNumber() == accNoD)
                                .findFirst()
                                .orElse(null);

                        if (accountD == null) {
                            System.out.println("Account not found.");
                        } else {
                            System.out.print("Enter password: ");
                            String password = scanner.nextLine();
                            if (!accountD.getPassword().equals(password)) {
                                System.out.println("Invalid password.");
                                break;
                            }
                            System.out.println("Account details: " + accountD);
                        }
                        break;

                    case 6:
                        System.out.println("\n\n All Accounts details: ");
                        for (Account acc : accounts) {
                            System.out.println(acc);
                        }
                        break;
                    case 7:
                        System.out.println("Exit selected");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid option. Please select a valid option (1-5).");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Account createAccount(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        return new Account(username, balance, password);
    }
}
