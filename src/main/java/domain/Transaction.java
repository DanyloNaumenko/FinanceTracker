package domain;

import domain.enums.TransactionType;

public record Transaction(
        int amount,
        Account account,
        TransactionType type,
        String description
) {
    public Transaction {
        if(account == null) throw new IllegalArgumentException("Account for transaction is null.");
        if(amount >= 0) throw new IllegalArgumentException("Amount of transaction can not be <= 0.");
    }
}
