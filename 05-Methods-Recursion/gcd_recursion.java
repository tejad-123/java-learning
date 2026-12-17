import java.util.Scanner;
public class gcd_recursion{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n1 , n2 ;
        System.out.print("enter the n1 : ");
        n1 = sc.nextInt();
        System.out.print("enter the n2 : ");
        n2 = sc.nextInt();
        System.out.println("GCD is "+n1+" and "+n2+" : "+gcd(n1,n2));
        sc.close();
    }
    static  int gcd(int n1 , int n2){
        if(n2 != 0)
            return gcd(n2,n1%n2);
        else
            return n1;
    }
}