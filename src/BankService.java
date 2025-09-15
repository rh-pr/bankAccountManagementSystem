import java.util.ArrayList;
import java.util.List;

public class BankService {
    private  List<BankAccount> accounts = new ArrayList<>();

    public BankAccount createSavingsAccount(String accountNumber, String holderName, double initialDeposit) {
    if (findAccount(accountNumber) != null) {
            System.out.println("Account number already exist: " + accountNumber);
            return null;
        }
        BankAccount acc = new SavingsAccount(accountNumber, holderName, initialDeposit);
        accounts.add(acc);
        return acc;
    }

    public BankAccount createCurrentAccount(String accountNumber, String holderName, double initialDeposit) {
        if (findAccount(accountNumber) != null) {
            System.out.println("Account number already exist: " + accountNumber);
            return null;
        }
        BankAccount acc = new CurrentAccount(accountNumber, holderName, initialDeposit);
        accounts.add(acc);
        return acc;
    }

    public BankAccount findAccount (String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) return acc;
        }
        return null;
    }

    public boolean deposit(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null) return false;
        acc.deposit(amount);
        acc.recordTransaction("DEPOSIT", amount);
        return true;
    }

    // Withdraw: returns true if success
    public boolean withdraw(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null || amount <= 0) return false;
        double before = acc.getBalance();
        acc.withdraw(amount);
        acc.recordTransaction("WITHDRAW", amount);
        return acc.getBalance() != before;
    }

    // Get balance (returns null if account not found)
    public Double getBalance(String accountNumber) {
        BankAccount acc = findAccount(accountNumber);
        return (acc == null) ? null : acc.getBalance();
    }


    // Optional: get transaction history
    public List<String> getTransactionHistory(String accountNumber) {
        BankAccount acc = findAccount(accountNumber);
        return (acc == null) ? null : acc.getTransactionHistory();
    }


    // Optional utility: list all account numbers (for quick debug / admin)
    public List<String> listAllAccounts() {
        List<String> out = new ArrayList<>();
        for (BankAccount a : accounts) out.add(a.getAccountNumber());
        return out;
    }


}
