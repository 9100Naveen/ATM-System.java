import java.util.ArrayList;

public class Bank {
    private String name;
    private int accountNumber;
    private long balance;
    private String mobile;
    private String email;
    private ArrayList<Transaction> history;

    public Bank(String name, int accountNumber, String mobile, String email) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.mobile = mobile;
        this.email = email;
        this.balance = 0;
        this.history = new ArrayList<>();
    }

    public Bank(String name, int accNo) {

    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public void deposit(long amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount");
            return;
        }
        balance += amount;
        history.add(new Transaction("Deposit", amount));
        System.out.println("✅ ₹" + amount + " deposited successfully!");
    }

    public void withdraw(long amount) {
        if (amount < 100) {
            System.out.println("❌ Minimum withdrawal is ₹1");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient balance");
            return;
        }
        balance -= amount;
        history.add(new Transaction("Withdraw", amount));
        System.out.println("✅ ₹" + amount + " withdrawn successfully!");
    }

    public void transfer(Bank receiver, float amount) {
        if (amount < 100) {
            System.out.println("❌ Minimum transfer is ₹1");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient balance");
            return;
        }

        this.balance -= amount;
        receiver.balance += amount;

        history.add(new Transaction("Transfer to " + receiver.getName(), amount));
        receiver.history.add(new Transaction("Received from " + this.name, amount));

        System.out.println("✅ ₹" + amount + " transferred to " + receiver.getName());
    }

    public void showBalance() {
        System.out.println("💰 Current Balance: ₹" + balance);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}