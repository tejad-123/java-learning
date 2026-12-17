import java.util.Scanner;
public class Aveerage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        System.out.println("Average of three number");
        System.out.print("A : ");
        a = sc.nextInt();
        System.out.print("B : ");
        b = sc.nextInt();
        System.out.print("C : ");
        c = sc.nextInt();
        System.out.println("Average is : "+((a+b+c)/3));
        sc.close();
    }
}
