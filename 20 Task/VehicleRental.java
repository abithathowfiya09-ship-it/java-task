import java.util.Scanner;

class Vehicle {
    String number, name;
    double price;

    double calculateRent(int days) {
        return price * days;
    }
}

class Car extends Vehicle {
    double calculateRent(int days) {
        return price * days * 1.10;
    }
}

class Bike extends Vehicle {
    double calculateRent(int days) {
        return price * days * 1.05;
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        String number = sc.nextLine();
        String name = sc.nextLine();
        double price = sc.nextDouble();
        int days = sc.nextInt();

        Vehicle v;

        if (type.equalsIgnoreCase("Car")) {
            v = new Car();
        } else {
            v = new Bike();
        }

        v.number = number;
        v.name = name;
        v.price = price;

        System.out.println("Vehicle Type: " + type);
        System.out.println("Vehicle Name: " + name);
        System.out.println("Total Rent: " + v.calculateRent(days));
    }
}