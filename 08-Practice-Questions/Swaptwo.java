import java.util.Scanner;
public class Swaptwo {
    public static void main(String[] args) {
        int a, b;
        Scanner sc = new Scanner (System.in);
        System.out.println("Swap two Number");
        System.out.print("Enter number A : ");
        a = sc.nextInt();
        System.out.print("Enter Number B : ");
        b = sc.nextInt();
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println("Number A : "+a);
        System.out.println("Number B : "+b);
        sc.close();
    }
}
