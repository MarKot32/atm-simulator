import java.util.ArrayList;

public class BankAccount {
    private double balance;
    private String accountNumber;
    private ArrayList<Transaction> transactions;

    public BankAccount(double initialBalance, String accountNumber) {
        this.balance = (initialBalance >= 0) ? initialBalance : 0;
        this.accountNumber = accountNumber;
        this.transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        transactions.add(new Transaction("DEPOSIT",amount,balance));
        return true;
    }
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL",amount,balance));
        return true;
    }

    public void printHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("\n--- Transaction History ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
        System.out.println("---------------------------");
    }

    public Transaction getLastTransaction() {
        if (transactions.isEmpty()) return null;
        return transactions.get(transactions.size() - 1);
    }
}
