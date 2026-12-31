import java.util.Scanner;

class SmartParkingFeeCalculator{

    static int calculateParkingFee(int hours) {
        int fee;

        if (hours <= 2) {
            fee = hours * 20;
        } 
        else if (hours <= 5) {
            fee = 40 + (hours - 2) * 15;
        } 
        else {
            fee = 40 + 45 + (hours - 5) * 10;
        }

        return fee;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hours = sc.nextInt();

        System.out.println("Parking Fee: " + calculateParkingFee(hours));
    }
}