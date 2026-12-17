import java.util.Scanner;

public class Rectangle{
    public static void main(String[] args) {
        int l;
        int b;
        System.out.println("Find area of rectangle");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length : ");
        l = sc.nextInt();
        System.out.print("Enter Width : ");
        b = sc.nextInt();
        System.out.println("Area of Rectangle : "+(l*b));

        sc.close();
    }
}