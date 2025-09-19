public class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(String accountHolderName, String accountNumber, double initialBalance, double overdraftLimit) {
        super(accountHolderName, accountNumber, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("CurrentAccount: " + amount + " withdrawn. Balance left: " + balance);
        } else {
            System.out.println("Withdrawal denied! Exceeds overdraft limit.");
        }
    }
}
