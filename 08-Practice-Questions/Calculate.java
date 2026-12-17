import java.util.Scanner;
public class Calculate {
    public static void main(String[] args) {
        int a,b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        System.out.print("Number A : ");
        a = sc.nextInt();
        System.out.print("Number B : ");
        b = sc.nextInt();
        System.out.println("Add is : "+(a+b));
        System.out.println("Subtraction is : "+(a-b));
        System.out.println("multiplyaction is : "+(a*b));
        System.out.println("Divide is : "+(a/b));
        sc.close();
    }
}
