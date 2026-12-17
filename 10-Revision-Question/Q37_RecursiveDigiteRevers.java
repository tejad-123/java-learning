import java.util.Scanner;

public class Q37_RecursiveDigiteRevers {
    // Create a recursive method that reverses the digits of a positive integer.
    static int DigiteReverse(int n,int rev){
        if(n==0)return rev;
        return DigiteReverse(n/10, rev*10+n%10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ente rthe number for revers the digit : ");
        int n = sc.nextInt();
        System.out.println("Revers is : "+DigiteReverse(n, 0));
        sc.close();
    }
}
