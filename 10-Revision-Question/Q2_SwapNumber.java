import java.util.Scanner;
public class Q2_SwapNumber {
    public static void main(String[] args) {
        // Write a program to swap two numbers using a third variable.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        System.out.print("A = ");
        int a = sc.nextInt();
        System.out.print("B = ");
        int b = sc.nextInt();
        int c = a + b;
        System.out.println("A = "+(c-a));
        System.out.println("B = "+(c-b));

        sc.close();
    }
}
