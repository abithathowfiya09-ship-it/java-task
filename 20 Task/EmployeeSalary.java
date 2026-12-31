import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    double calculateSalary() {
        return salary;
    }
}

class Developer extends Employee {
    double calculateSalary() {
        return salary + salary * 20 / 100;
    }
}

class Manager extends Employee {
    double calculateSalary() {
        return salary + salary * 40 / 100;
    }
}

public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double salary = sc.nextDouble();

        Employee e;

        if (type.equalsIgnoreCase("Developer")) {
            e = new Developer();
        } else {
            e = new Manager();
        }

        e.id = id;
        e.name = name;
        e.salary = salary;

        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " + e.calculateSalary());
    }
}