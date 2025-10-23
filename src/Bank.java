import java.util.HashMap;

public class Bank {
    private HashMap<String, BankAccount> accounts = new HashMap<>();

    public void createAccount(String accountNumber, String holderName) {
        if (!accounts.containsKey(accountNumber)) {
            accounts.put(accountNumber, new BankAccount(accountNumber, holderName));
            System.out.println("Account created successfully.");
        } else {
            System.out.println("Account number already exists.");
        }
    }

    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
}