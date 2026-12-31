import java.util.Scanner;

class EmployeePerformanceAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int total = a + b + c;
        double average = total / 3.0;

        String grade;

        if (a < 35 || b < 35 || c < 35) {
            grade = "Fail";
        } 
        else if (average >= 90) {
            grade = "A";
        } 
        else if (average >= 80) {
            grade = "B";
        } 
        else if (average >= 70) {
            grade = "C";
        } 
        else if (average >= 60) {
            grade = "D";
        } 
        else {
            grade = "Fail";
        }

        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Grade: " + grade);
    }
}