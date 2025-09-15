import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class BankAccount {
    private final String accountNumber;
    private double balance;
    private String accountHolderName;

    private final List<String> transactionHistory = new ArrayList<>();
    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public BankAccount(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
    }

    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
    public  double getBalance() {
        return balance;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String newAccountHolderName) {
        accountHolderName = newAccountHolderName;
    }

    public void setBalance(double newBalance) {
        balance = newBalance;
    }
    protected void recordTransaction(String type, double amount) {
        String time = LocalDateTime.now().format(DTF);
        transactionHistory.add(String.format("%s %s %.2f (balance: %.2f)", time, type, amount, balance));
    }


    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }


    public abstract void withdraw(double amount);
}
