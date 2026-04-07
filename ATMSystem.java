import java.util.HashMap;
import java.util.Scanner;
import java.util.Random;

public class ATMSystem {

    static HashMap<Integer, Bank> accounts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Bank Transfer");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: checkBalance(); break;
                case 5: transfer(); break;
                case 6: history(); break;
                case 7:
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
    static int generateAccountNumber() {
        Random rand = new Random();
        int accNo;
        do {
            accNo = rand.nextInt(900000) + 100000; // 6-digit number
        } while (accounts.containsKey(accNo)); // ensure uniqueness
        return accNo;
    }

    static void createAccount() {
        sc.nextLine(); // clear buffer

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        // 📱 Mobile validation
        String mobile;
        while (true) {
            System.out.print("Enter Mobile (10 digits): ");
            mobile = sc.nextLine();
            if (mobile.matches("\\d{10}")) break;
            System.out.println("❌ Invalid mobile number");
        }

        // 📧 Email validation
        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = sc.nextLine();
            if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) break;
            System.out.println("❌ Invalid email");
        }

        int accNo = generateAccountNumber();

        Bank acc = new Bank(name, accNo, mobile, email);
        accounts.put(accNo, acc);

        System.out.println("✅ Account created successfully!");
        System.out.println("Your Account Number: " + accNo);
    }

    static Bank getAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        if (!accounts.containsKey(accNo)) {
            System.out.println("❌ Account not found");
            return null;
        }
        return accounts.get(accNo);
    }

    static void deposit() {
        Bank acc = getAccount();
        if (acc == null) return;

        System.out.print("Enter amount: ");
        long amt = sc.nextLong();
        acc.deposit(amt);
    }

    static void withdraw() {
        Bank acc = getAccount();
        if (acc == null) return;

        System.out.print("Enter amount: ");
        long amt = sc.nextLong();
        acc.withdraw(amt);
    }

    static void checkBalance() {
        Bank acc = getAccount();
        if (acc == null) return;

        acc.showBalance();
    }

    static void transfer() {
        System.out.print("Enter Sender Account Number: ");
        int senderNo = sc.nextInt();

        System.out.print("Enter Receiver Account Number: ");
        int receiverNo = sc.nextInt();

        if (!accounts.containsKey(senderNo) || !accounts.containsKey(receiverNo)) {
            System.out.println("❌ Invalid account number");
            return;
        }
        if(senderNo==receiverNo){
            System.out.println("can't send to same account");
            return;
        }

        Bank sender = accounts.get(senderNo);
        Bank receiver = accounts.get(receiverNo);

        System.out.print("Enter amount: ");
        long amt = sc.nextLong();

        sender.transfer(receiver, amt);
    }

    static void history() {
        Bank acc = getAccount();
        if (acc == null) return;

        acc.showHistory();
    }
}