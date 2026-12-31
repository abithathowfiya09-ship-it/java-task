import java.util.Scanner;

class DigitalWalletTransactionAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int deposit = 0;
        int withdraw = 0;

        for (int i = 1; i <= n; i++) {
            int amount = sc.nextInt();

            if (amount > 0) {
                deposit = deposit + amount;
            } else {
                withdraw = withdraw + (-amount);
            }
        }

        int net = deposit - withdraw;

        System.out.println("Total Deposits: " + deposit);
        System.out.println("Total Withdrawals: " + withdraw);
        System.out.println("Net Amount: " + net);
    }
}