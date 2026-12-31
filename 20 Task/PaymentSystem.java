import java.util.Scanner;

class Payment {
    double processPayment(double amount) {
        return amount;
    }
}

class UPIPayment extends Payment {
    double processPayment(double amount) {
        return amount + amount * 1 / 100;
    }
}

class CardPayment extends Payment {
    double processPayment(double amount) {
        return amount + amount * 2 / 100;
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        double amount = sc.nextDouble();

        Payment p;

        double charge;

        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
            charge = amount * 1 / 100;
        } else {
            p = new CardPayment();
            charge = amount * 2 / 100;
        }

        double total = p.processPayment(amount);

        System.out.println("Payment Method: " + type);
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + total);
    }
}