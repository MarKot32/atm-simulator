import javax.swing.*;
import java.util.Scanner;

public class Atm {
    private BankAccount account;
    private Scanner scanner;

    public Atm(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void showBalance() {
        System.out.print("Balance: €" + account.getBalance());
    }

    public void run(){
        System.out.println("Welcome! Account: " + account.getAccountNumber());

        while(true){
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice){
                case 1 -> checkBalance();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> printHistory();
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    private void printMenu(){
        System.out.println("===============");
        System.out.println("  ATM MENU");
        System.out.println("===============");
        System.out.println("1. Check balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transaction history");
        System.out.println("5. Exit");
    }
    private void checkBalance(){
        System.out.printf("Current balance: €%.2f%n", account.getBalance());
    }

    private void deposit(){
        double amount = readDouble("Enter amount to deposit: ");
        if (account.deposit(amount)){
            System.out.printf("Deposited $%.2f successfully.%n", amount);
        } else {
            System.out.println("Invalid amount. Deposit must be greater than $0.");
        }
    }

    private void withdraw(){
        double amount = readDouble("Enter amount to withdraw: ");
        if (account.withdraw(amount)){
            System.out.printf("Withdrew $%.2f successfully.%n", amount);
        } else {
            System.out.println("Failed. Check amount and available balance.");
        }
    }

    private void printHistory(){
        account.printHistory();
    }

    private int readInt(String prompt) {
        while(true){
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            scanner.nextLine();
            System.out.println("Please enter a whole number.");
        }
    }
    private double readDouble(String prompt) {
        while(true){
            System.out.println(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            }
            scanner.nextLine();
            System.out.println("Please enter a valid amount.");
        }
    }
}
