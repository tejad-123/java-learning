import java.util.Scanner;
public class Q32_MethodFactorial {
    // Create a method factorial(int n) that returns the factorial of a non-negative integer. Handle invalid inputs appropriately.
    static int Factorial(int n){
        int count = 1;
        for(int i =1;i<=n;i++){
            count = i * count;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n = sc.nextInt();

        System.out.println(Factorial(n));

        sc.close();
    }
}
