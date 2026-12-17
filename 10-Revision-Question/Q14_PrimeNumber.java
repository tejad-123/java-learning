import java.util.Scanner;
public class Q14_PrimeNumber {
    public static void main(String[] args) {
        // Check whether a given integer is prime. Your program should also handle 0, 1 and negative numbers correctly.
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the -1 to exit program ");
        while (true) {
        System.out.println("Enter the integer: ");
        int n = sc.nextInt();
        
        if (n == -1) {
                System.out.println("Program terminated. Goodbye!");
                break;
            }

        boolean isPrime = true;

        if(n<=1){
            isPrime = false;
        }else{
            for(int i = 2;i*i<=
                n;i++){
                if(n%i==0){
                    isPrime = false;
                    break;
                }
            }
        }
        if(isPrime){
            System.out.println(n+" is a Prime number");
        }else{
            System.out.println(n+" is not a prime number");
        }
    }
        
        sc.close();
    }
}
