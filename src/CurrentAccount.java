public class CurrentAccount extends  BankAccount {

    public CurrentAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
    }

    @Override
    public void withdraw(double amount) {
        double currentBalance = getBalance();
        if (currentBalance - amount >= -500) {
            double newBalance = currentBalance - amount;
            setBalance((newBalance));
        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }
}
