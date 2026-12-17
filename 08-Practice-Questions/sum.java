import java.util.Scanner;
public class sum {
    public static void main(String[] args) {
    /*   int a = 3;
        int b = 5;
        System.out.println(a+b);
    */
    
        Scanner sc = new Scanner(System.in);
        int a;
        int b;
        System.out.print("Enter the number A : ");
        a = sc.nextInt();
        System.out.print("Enter the number B : ");
        b = sc.nextInt();
        System.out.println("Sum of A and B : "+(a+b));


        sc.close();
    }
}
