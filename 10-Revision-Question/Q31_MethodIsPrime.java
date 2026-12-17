 import java.util.Scanner;
public class Q31_MethodIsPrime {
    // Create a method isPrime(int n) that returns whether the given number is prime. Call it for several different numbers.
    static boolean isPrime(int n){
        if(n<=1){
            return false;
        }else{
            for(int i = 2;i*i<=n;i++){
                if(n%i==0){
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        if(isPrime(n)){
            System.out.println("prime");
        }else{
            System.out.println("not prime");
        }
        sc.close();
    }
}
