import java.util.Scanner;
public class Q6_Calculater{
    public static void main(String[] args) {
        // Take two integers as input and display their sum, difference, product, quotient and remainder.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number A : ");
        double a = sc.nextDouble();
        System.out.print("Enter the number B : ");
        double b = sc.nextDouble();
        System.out.print("Enter the Symmbol : ");
        char ch = sc.next().charAt(0);
        switch(ch){
            case '+' : 
                System.out.println("Sum is = "+(a+b));
                break;
            case '-' :
                System.out.println("Minus is = "+(a-b));
                break;
            case '*' :
                System.out.println("Multiply is = "+(a*b));
                break;
            case '/' :
                double c = a/b;
                System.out.println("Divided is = "+c);
                break;
            default :
                System.out.println("Invalead symmbal");
                break;
        }
        sc.close();
    }
}