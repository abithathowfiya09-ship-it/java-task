 
import java.util.Scanner;
import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Sentence 1: ");
        String s1 = sc.nextLine();

        System.out.print("Sentence 2: ");
        String s2 = sc.nextLine();

        s1 = s1.toLowerCase().replaceAll("\\s", "");
        s2 = s2.toLowerCase().replaceAll("\\s", "");

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("Both sentences are Anagrams");
        } else {
            System.out.println("Both sentences are Not Anagrams");
        }

        sc.close();
    }
}

 
    
