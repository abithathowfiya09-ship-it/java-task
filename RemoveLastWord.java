import java.util.Scanner;

public class RemoveLastWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        int index = str.lastIndexOf(" ");

        String result = str.substring(0, index);

        System.out.println(result);

        sc.close();
    }
} 
    
