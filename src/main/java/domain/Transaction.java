package domain;

import domain.enums.TransactionType;

public record Transaction(
        int amount,
        TransactionType type,
        String description
) {
    public Transaction {
        if(amount >= 0) throw new IllegalArgumentException("Amount of transaction can not be <= 0.");
    }
}
