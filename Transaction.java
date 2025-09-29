package Account_Management;

import java.time.LocalDate;

public class Transaction {
    private String transactionType; // "deposit" or "withdraw"
    private double amount;
    private String date; // For simplicity, using String. In real applications, consider using Date or LocalDateTime.

    public Transaction(String transactionType, double amount) {
        this.transactionType = transactionType;
        this.amount = amount;
        this.date = LocalDate.now().toString();
    }

    // Getters
    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionType='" + transactionType + '\'' +
                ", amount=" + amount +
                ", date='" + date + '\'' +
                '}';
    }
}
