import java.util.Scanner;

class ProductPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        int total = 0;

        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();
            list.add(price);
            total = total + price;
        }

        int highest = Collections.max(list);
        int lowest = Collections.min(list);

        System.out.println("Product Prices: " + list);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + highest);
        System.out.println("Lowest Price: " + lowest);
    }
}