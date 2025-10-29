import java.io.*;
import java.util.*;

public class BankService {
    private List<BankAccount> accounts = new ArrayList<>();

    public void createAccount(String accountNumber, String holderName, String type, double initialDeposit) {
        BankAccount account;
        if (type.equalsIgnoreCase("savings")) {
            account = new SavingsAccount(accountNumber, holderName, initialDeposit);
        } else {
            account = new CurrentAccount(accountNumber, holderName, initialDeposit);
        }
        accounts.add(account);
        System.out.println("✅ Account created successfully: " + account);
    }

    public BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    public void deposit(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc != null)
            acc.deposit(amount);
        else
            System.out.println("Account not found.");
    }

    public void withdraw(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc != null)
            acc.withdraw(amount);
        else
            System.out.println("Account not found.");
    }

    public void checkBalance(String accountNumber) {
        BankAccount acc = findAccount(accountNumber);
        if (acc != null)
            System.out.println("Balance: " + acc.getBalance());
        else
            System.out.println("Account not found.");
    }

    public void viewAllAccounts() {
        if (accounts.isEmpty())
            System.out.println("No accounts yet.");
        else
            accounts.forEach(System.out::println);
    }

    public void saveToFile(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(accounts);
            System.out.println("✅ Accounts saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}
