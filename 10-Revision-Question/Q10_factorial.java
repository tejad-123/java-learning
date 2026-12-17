import java.util.Scanner;
public class Q10_factorial {
    public static void main(String[] args) {
        // Calculate the factorial of a given non-negative integer using a loop.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n number for factorial : ");
        int n = sc.nextInt();
        int count = 1;
        for(int i = n;i>=1;i--){
            count = count * i;
        }
        System.out.println("The factorial is = "+count);

        sc.close();
    }
}
