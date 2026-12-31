import java.util.Scanner;

class BankAccount {
    private int accountNumber;
    private String name;
    private double balance;

    void setDetails(int a, String n, double b) {
        accountNumber = a;
        name = n;
        balance = b;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        }
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance");
        } else if (amount > 0) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        }
    }

    double getBalance() {
        return balance;
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount b = new BankAccount();

        int number = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double balance = sc.nextDouble();
        double deposit = sc.nextDouble();
        double withdraw = sc.nextDouble();

        b.setDetails(number, name, balance);

        System.out.println("Account Holder: " + name);

        b.deposit(deposit);
        b.withdraw(withdraw);

        System.out.println("Final Balance: " + b.getBalance());

        sc.close();
    }
}