import java.util.List;

public class BankAccountManagementSystem {
    public static void main(String[] args) {
        BankService service = new BankService();
        System.out.println("Welcome to the Bank Account Management System");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputUtils.getInt("Choose an option: ");
            switch (choice) {
                case 1:
                    createAccountFlow(service);
                    break;
                case 2:
                    depositFlow(service);
                    break;
                case 3:
                    withdrawFlow(service);
                    break;
                case 4:
                    checkBalanceFlow(service);
                    break;
                case 5:
                    transactionHistoryFlow(service);
                    break;
                case 6:
                    System.out.println("Goodbye — thanks for using the system!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println(); // blank line between operations
        }
    }


    private static void printMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. View Transaction History");
        System.out.println("6. Exit");
    }

    private static void createAccountFlow(BankService service) {
        System.out.println("\n-- Create Account --");
        System.out.println("1. Savings Account (min balance $100)");
        System.out.println("2. Current Account (overdraft up to -$500)");
        int t = InputUtils.getInt("Choose account type (1 or 2): ");
        String accNo = InputUtils.getString("Account number: ");
        if (service.findAccount(accNo) != null) {
            System.out.println("An account with that number already exists.");
            return;
        }
        String name = InputUtils.getString("Account holder name: ");
        double initial = InputUtils.getDouble("Initial deposit (0 allowed): ");
        BankAccount acc = null;
        if (t == 1) {
            acc = service.createSavingsAccount(accNo, name, initial);
        } else if (t == 2) {
            acc = service.createCurrentAccount(accNo, name, initial);
        } else {
            System.out.println("Invalid account type.");
            return;
        }
        if (acc != null) System.out.println("Account created successfully: " + acc.getAccountNumber());
        else System.out.println("Failed to create account.");
    }



    private static void depositFlow(BankService service) {
        System.out.println("\n-- Deposit --");
        String accNo = InputUtils.getString("Account number: ");
        double amt = InputUtils.getDouble("Amount to deposit: ");
        boolean ok = service.deposit(accNo, amt);
        if (ok) System.out.println("Deposit successful. New balance: " + service.getBalance(accNo));
        else System.out.println("Deposit failed. Check account number and amount.");
    }


    private static void withdrawFlow(BankService service) {
        System.out.println("\n-- Withdraw --");
        String accNo = InputUtils.getString("Account number: ");
        double amt = InputUtils.getDouble("Amount to withdraw: ");
        boolean ok = service.withdraw(accNo, amt);
        if (ok) System.out.println("Withdrawal successful. New balance: " + service.getBalance(accNo));
        else System.out.println("Withdrawal failed. Check account number, amount, or account limits.");
    }

    private static void checkBalanceFlow(BankService service) {
        System.out.println("\n-- Check Balance --");
        String accNo = InputUtils.getString("Account number: ");
        Double b = service.getBalance(accNo);
        if (b == null) System.out.println("Account not found.");
        else System.out.printf("Balance for %s: %.2f\n", accNo, b);
    }

    private static void transactionHistoryFlow(BankService service) {
        System.out.println("\n-- Transaction History --");
        String accNo = InputUtils.getString("Account number: ");
        List<String> hist = service.getTransactionHistory(accNo);
        if (hist == null) {
            System.out.println("Account not found.");
            return;
        }
        if (hist.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        System.out.println("Transactions for " + accNo + ":");
        for (String s : hist) System.out.println(s);
    }

}




