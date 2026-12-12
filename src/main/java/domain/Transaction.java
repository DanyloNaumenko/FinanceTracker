package domain;

import domain.enums.TransactionType;

import java.util.UUID;

public record Transaction(
        int amount,
        TransactionType type,
        String description,
        UUID id
) {
    public Transaction {
        if(amount <= 0) throw new IllegalArgumentException("Amount of transaction can not be <= 0.");
    }
}
