import java.util.Scanner;

public class Q38_RecursiveFibonacci {
    // Create a recursive method that returns the nth Fibonacci number. Test it with different values of n.
    static int Fibonacci(int n,int first ,int second){
        if(n==0)return second;
        int sum = first + second;
        return Fibonacci(n-1, second, sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        System.out.println(Fibonacci(n,0,1));
        sc.close();
    }
}