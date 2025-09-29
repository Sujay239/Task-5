package Account_Management;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private String username;
    private int accountNumber;
    private double balance;
    private String password;
    private final List<Transaction> transactionHistory;

    public Account(String username,double balance, String password) {
        this.username = username;
        this.accountNumber = generateAccountNumber();
        this.balance = balance;
        this.password = password;
        this.transactionHistory = new ArrayList<>();
    }
       
    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Transaction> getTransactionHistory() {
        return this.transactionHistory;
    }
    
    @Override
    public String toString() {
        return "username='" + username + '\'' +
                ", accountNumber=" + accountNumber +
                ", balance=" + balance +
                ", password='" + password + '\'';
    }


    private int generateAccountNumber() {
        return AccountNumberGenerator.generateAccountNumber();
    }

}
