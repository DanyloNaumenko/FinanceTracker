package domain;

import Utilities.ConsoleLogger;
import abstractions.ILogger;
import abstractions.IStorage;
import data.LocalTransactionStorage;
import domain.enums.TransactionType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Account {

    public Account(int initialMainBalance, int initialSavingsBalance) {
        id = UUID.randomUUID();
        mainBalance = initialMainBalance;
        savingsBalance = initialSavingsBalance;
        logger = new ConsoleLogger();
        storage = LocalTransactionStorage.create();
    }

    private final ILogger logger;
    private final IStorage<Transaction> storage;

    private final UUID id;
    private int mainBalance;
    private int savingsBalance;

    public UUID getId() { return id; }
    public int getMainBalance() { return mainBalance; }
    public int getSavings() { return savingsBalance; }
    public List<Transaction> getTransactions() { return storage.getAll(); }

    public Transaction deposit(int value, String description) {

        Transaction transaction;

        try {
            transaction = new Transaction(value, TransactionType.INCOME, description, UUID.randomUUID());
            storage.add(transaction);
        } catch (IllegalArgumentException ex) {
            logger.Log(ex.getMessage());
            return null;
        }

        mainBalance += value;
        return transaction;
    }

    public Transaction withdraw(int value, String description) {

        Transaction transaction;

        try {
            transaction = new Transaction(value, TransactionType.EXPENSE, description, UUID.randomUUID());
            storage.add(transaction);
        } catch (IllegalArgumentException ex) {
            logger.Log(ex.getMessage());
            return null;
        }

        mainBalance -= value;
        return transaction;
    }

    public boolean transferToSavings(int value) {

        if(value <= 0) return false;

        mainBalance -= value;
        savingsBalance += value;

        return true;
    }

    public boolean transferToMain(int value) {

        if(value <= 0) return false;

        savingsBalance -= value;
        mainBalance += value;

        return true;
    }
}