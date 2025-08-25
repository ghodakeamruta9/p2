package cog.test;
import java.util.Scanner;

public class Pal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        // Clean the string
        str = str.replaceAll("\\s", "").toLowerCase();

        boolean ispal = true;
        int start = 0;
        int end = str.length() - 1;

        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                ispal = false;
                break;
            }
            start++;
            end--;
        }

        if (ispal) {
            System.out.println("Pal");
        } else {
            System.out.println("Not a Pal");
        }

        sc.close();  // ✅ Always close Scanner to avoid resource leak
    }
}
