import java.util.Scanner;

public class Square {
    public static void main(String[] args) {
        int a ;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        a = sc.nextInt();
        System.out.println("Square of the Number : "+(a*a));
        sc.close();
    }
}
