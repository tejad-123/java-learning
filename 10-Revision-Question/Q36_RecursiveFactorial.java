import java.util.Scanner;
public class Q36_RecursiveFactorial {
    // Create a recursive method to calculate the factorial of a non-negative integer.
    static int factorial(int n){
        if(n==0)return 1;
        return n*factorial(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number for factorial : ");
        int n = sc.nextInt();
        System.out.println("factorial is : "+factorial(n));
        sc.close();
    }
}
