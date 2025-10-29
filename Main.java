import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService();
        Scanner sc = new Scanner(System.in);
        int choice;
        try (Scanner scanner = new Scanner(System.in)) {
            int number = 0;

            while (true) {
                System.out.print("Enter a number (must be 10): ");
                number = scanner.nextInt();

                if (number == 10) {
                    System.out.println("✅ Correct! You entered 10.");
                    break;
                } else {
                    System.out.println("❌ Invalid! Please enter 10 again.");
                }
            }
        }

        do {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Save to File");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter type (Savings/Current): ");
                    String type = sc.nextLine();
                    System.out.print("Enter initial deposit: ");
                    double dep = sc.nextDouble();
                    bank.createAccount(accNum, name, type, dep);
                    break;
                case 2:
                    System.out.print("Enter account number: ");
                    accNum = sc.nextLine();
                    System.out.print("Enter deposit amount: ");
                    dep = sc.nextDouble();
                    bank.deposit(accNum, dep);
                    break;
                case 3:
                    System.out.print("Enter account number: ");
                    accNum = sc.nextLine();
                    System.out.print("Enter withdraw amount: ");
                    double w = sc.nextDouble();
                    bank.withdraw(accNum, w);
                    break;
                case 4:
                    System.out.print("Enter account number: ");
                    accNum = sc.nextLine();
                    bank.checkBalance(accNum);
                    break;
                case 5:
                    bank.viewAllAccounts();
                    break;
                case 6:
                    System.out.print("Enter filename to save: ");
                    String file = sc.nextLine();
                    bank.saveToFile(file);
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 7);

        sc.close();
    }
}
