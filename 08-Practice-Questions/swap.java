import java.util.Scanner;
public class swap {
    public static void main(String[] args) {
        int a,b,c;
        System.out.println("Swap two number");
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Number A : ");
        a=sc.nextInt();
        System.out.print("Enter Number B : ");
        b=sc.nextInt();
        c = a+b;
        a = c-a;
        b = c-b;
        System.out.println("Nnumber A : "+a);
        System.out.println("Nnumber B : "+b);
        sc.close();
    }
}
