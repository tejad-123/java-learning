import java.util.Scanner;

public class Q5_UniCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write a program to print the Unicode character corresponding to a given integer value.
        // System.out.println((char)97);
        // char standarChar = 97;
        // System.out.println(standarChar);
        // char  ch = '1';
        // int unicode = ch;
        // System.out.println(unicode);
        // Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character or symbol:");
        String input = sc.nextLine();

        int unicode = input.codePointAt(0);

        System.out.println("Unicode decimal: " + unicode);
        System.out.printf("Unicode format: U+%04X%n", unicode);
        sc.close();
    }
}
