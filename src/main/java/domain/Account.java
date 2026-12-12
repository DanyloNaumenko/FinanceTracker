package domain;

import Utilities.ConsoleLogger;
import abstractions.ILogger;
import domain.enums.TransactionType;

import java.util.ArrayList;
import java.util.List;

public class Account {

    public Account(int initialMainBalance, int initialSavingsBalance) {
        mainBalance = initialMainBalance;
        savingsBalance = initialSavingsBalance;
        transactions = new ArrayList<>();
        logger = new ConsoleLogger();
    }

    private final ILogger logger;
    private final ArrayList<Transaction> transactions;
    private int mainBalance;
    private int savingsBalance;



    public int getMainBalance() {
        return mainBalance;
    }
    public int getSavings() {
        return savingsBalance;
    }
    public List<Transaction> getTransactions() {
        return List.copyOf(transactions);
    }

    public Transaction deposit(int value, String description) {
        if(value <= 0) return null;
        Transaction transaction = null;
        mainBalance += value;
        try {
            transaction = new Transaction(value, TransactionType.INCOME, description);
            transactions.add(transaction);
        } catch (IllegalArgumentException ex) {
            logger.Log(ex.getMessage());
            return null;
        }
        return transaction;
    }
    public Transaction withdraw(int value, String description) {
        if(value <= 0) return null;
        Transaction transaction = null;
        mainBalance -= value;
        try {
            transaction = new Transaction(value, TransactionType.EXPENSE, description);
            transactions.add(transaction);
        } catch (IllegalArgumentException ex) {
            logger.Log(ex.getMessage());
            return null;
        }
        return transaction;
    }
    public boolean transfer_to_savings(int value) {
        if(value <= 0) return false;
        mainBalance -= value;
        savingsBalance += value;
        return true;
    }
    public boolean transfer_to_main(int value) {
        if(value <= 0) return false;
        savingsBalance -= value;
        mainBalance += value;
        return true;
    }
}