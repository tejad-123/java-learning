import java.util.Scanner;
public class Largenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Find bigest number in Two");
        System.out.print("Enter number A : ");
        double a = sc.nextDouble();
        System.out.print("Enter number B : ");
        double b = sc.nextDouble();
        String A = a > b ? "A is Great " : "B is Great" ;
        System.out.println(A);
        sc.close();
    }
}
