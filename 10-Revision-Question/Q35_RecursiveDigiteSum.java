import java.util.Scanner;
public class Q35_RecursiveDigiteSum {
    // Create a recursive method digitsSum(int n) that returns the sum of the digits of a positive integer.
    static int DigitSum(int n){
        if(n==0)return 0;
        return n%10 + DigitSum(n/10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        System.out.println(DigitSum(n));
        sc.close();
    }
}
