import java.util.Scanner;

public class Rimender {
    public static void main(String[] args) {
        float a,b;
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        System.out.print("Number A : ");
        a = sc.nextFloat();
        System.out.print("Number B : ");
        b = sc.nextFloat();
        System.out.println("The divided is : "+(a/b));
        System.out.println("The rimender is : "+(a%b));

        sc.close();
    }
}
