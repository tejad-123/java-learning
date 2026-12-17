import java.util.Scanner;
public class TJ_34_Recursion {
    // factorial9(0) = 1
    // factorial(n) = n * n-1 *....1
    // factorial(5) = 5 * 4 * 3 * 2 * 1 = 120
    // factorial(n) = n * factorial(n - 1)
    static int factorial(int n){
        if(n==0 || n==1){
            return  1;
        }else{
            return n*factorial(n-1);
        }
    }
    static int Factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            int sum = 1;
            for (int i = n; 1 < i; i--) {
                sum *= i;
            }
            return sum;
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the n : ");
        int n = sc.nextInt();
        System.out.println("The value of factorial of n is : "+factorial(n));
        System.out.println("The value of factorial of n is : "+Factorial(n));

        sc.close();
    }
}
