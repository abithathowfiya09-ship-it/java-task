import java.util.Scanner;

class EmployeeSalaryManagement{
    int id;
    String name;
    int salary;
    int bonus;

    void accept(int i, String n, int s, int b) {
        id = i;
        name = n;
        salary = s;
        bonus = b;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + (salary + bonus));
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EmployeeSalaryManagement e = new EmployeeSalaryManagement();

        int id = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();
        int salary = sc.nextInt();
        int bonus = sc.nextInt();

        e.accept(id, name, salary, bonus);
        e.display();
    }
}