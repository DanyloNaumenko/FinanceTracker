package domain;

public class Account {

    public Account(int initialMainBalance, int initialSavingsBalance) {
        mainBalance = initialMainBalance;
        savingsBalance = initialSavingsBalance;
    }

    private int mainBalance;
    private int savingsBalance;


    public int getMainBalance() {
        return mainBalance;
    }
    public int getSavings() {
        return savingsBalance;
    }

    public boolean deposit(int value) {
        if(value <= 0) return false;
        mainBalance += value;
        return true;
    }
    public boolean withdraw(int value) {
        if(value <= 0) return false;
        mainBalance -= value;
        return true;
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