import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter account number: ");
                    String accNum = scanner.nextLine();
                    System.out.print("Enter account holder name: ");
                    String name = scanner.nextLine();
                    bank.createAccount(accNum, name);
                    break;
                case "2":
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();
                    BankAccount acc = bank.getAccount(accNum);
                    if (acc != null) {
                        System.out.print("Enter amount to deposit: ");
                        double amt = scanner.nextDouble();
                        scanner.nextLine(); // consume newline
                        acc.deposit(amt);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case "3":
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();
                    acc = bank.getAccount(accNum);
                    if (acc != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double amt = scanner.nextDouble();
                        scanner.nextLine(); // consume newline
                        acc.withdraw(amt);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case "4":
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();
                    acc = bank.getAccount(accNum);
                    if (acc != null) {
                        System.out.println("Balance: " + acc.getBalance());
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case "5":
                    System.out.println("Thank you for using our banking system!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (!choice.equals("5"));

        scanner.close();
    }
}