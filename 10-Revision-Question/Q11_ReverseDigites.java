import java.util.Scanner;
public class Q11_ReverseDigites {
    public static void main(String[] args) {
        // Take an integer and reverse its digits using a while loop.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int a = 0;
        while(n>0){
            a = a*10+n%10;
            n = n/10;
        }
        System.out.println(a);

        sc.close();
    }
}
