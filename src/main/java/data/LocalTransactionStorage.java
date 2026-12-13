package data;

import abstractions.IStorage;
import domain.Transaction;

import java.util.*;

public class LocalTransactionStorage implements IStorage<Transaction> {

    private LocalTransactionStorage() {
        transactions = new HashMap<>();
    }

    private static LocalTransactionStorage instance;

    public static LocalTransactionStorage create() {
        if(instance == null) {
            instance = new LocalTransactionStorage();
        }
        return instance;
    }

    private final Map<UUID, Transaction> transactions;


    @Override
    public boolean add(Transaction transaction) {
        if(transactions.containsKey(transaction.id())) return false;

        transactions.put(transaction.id(), transaction);
        return true;
    }

    @Override
    public boolean delete(UUID id) {
        if(!transactions.containsKey(id)) return false;

        transactions.remove(id);
        return true;
    }

    @Override
    public Transaction getById(UUID id) {
        return transactions.get(id);
    }

    @Override
    public List<Transaction> getAll() {
        return new ArrayList<>(transactions.values());
    }

    @Override
    public Transaction update(UUID id, Transaction transaction) {
        return transactions.replace(id, transaction);
    }
}
