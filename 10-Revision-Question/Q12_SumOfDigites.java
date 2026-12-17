import java.util.Scanner;
public class Q12_SumOfDigites {
    public static void main(String[] args) {
        // Calculate the sum of all digits of a given positive integer.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int a = 0;
        while(n>0){
            a = a+n%10;
            n = n/10;
        }
        System.out.println(a);
        sc.close();
    }
}
