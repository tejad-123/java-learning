import java.util.Scanner;
public class Expreation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      // Write a program to evaluate the expression (a + b) * c
        System.out.println("The Expreation is : (a + b ) * c");
        System.out.print("Enter a : ");
        double a = sc.nextDouble();
        System.out.print("Enter b : ");
        double b = sc.nextDouble();
        System.out.print("Enter c : ");
        double c = sc.nextDouble();
        double d = (a + b )*c ;
        System.out.println("Evaluated expression : "+d);
        sc.close();
    }
}
