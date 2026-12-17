import java.util.Scanner;
public class Q13_Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Check whether a given integer is a palindrome. For example, 121 is a palindrome, but 123 is not.
        int n = sc.nextInt();
        int n1 = n;
        int a = 0;
        while(n>0){
            a = a*10+n%10;
            n = n/10;
        }
        if(a==n1){
            System.out.println("palindrome");
        }else{
            System.out.println("not palindrome");
        }
        sc.close();
    }
}
