import java.util.Scanner;
//Create a method isEven(int n) that returns true if the number is even and false otherwise.
public class Q30_MethodEvenOrOdd {
    static boolean isEven(int n){
        if(n%2==0){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number : ");
        int n = sc.nextInt();
        System.out.println(isEven(n));
        sc.close();
    }
}
