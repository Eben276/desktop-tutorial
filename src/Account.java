public class Account {
    private final String accountNumber;
    private int pin;
    private double balance;
    private double dailyLimit;
    private double withdrawnToday;

    public Account(String accountNumber, int pin, double balance, double dailyLimit) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
        this.dailyLimit = dailyLimit;
        this.withdrawnToday = 0;
    }

    public boolean validatePin(int inputPin) {
        return this.pin == inputPin;
    }

    public boolean withdraw(double amount, int pinInput) {
        if (!validatePin(pinInput)) {
            return false;
        }
        if (amount <= balance && (withdrawnToday + amount) <= dailyLimit) {
            balance -= amount;
            withdrawnToday += amount;
            return true;
        }
        return false;
    }

    public void resetDailyCounter() {
        this.withdrawnToday = 0;
    }

    // Getters for testing
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public double getDailyLimit() {
        return dailyLimit;
    }

    public double getWithdrawnToday() {
        return withdrawnToday;
    }
}
