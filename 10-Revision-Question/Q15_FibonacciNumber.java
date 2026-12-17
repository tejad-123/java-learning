import java.util.Scanner;
public class Q15_FibonacciNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take n as input and print the first n Fibonacci numbers using a loop.
        System.out.println("Enter the Number : ");
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        int sum = a+b;
        for(int i=0;i<=n;i++){
            System.out.println(sum);
            sum = a+b;
            a = b;
            b = sum;
        }


        sc.close();
    }
}
