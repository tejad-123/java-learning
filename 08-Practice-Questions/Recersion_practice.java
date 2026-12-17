import java.util.Scanner;
public class Recersion_practice {
    static int fibonacci(int n,int sum1 ,int sum2){
        if(n==0){
            return sum1;
        }
        int next = sum1+sum2;
        return fibonacci(n-1,sum2,next); 
    }
    static int reversedNumber(int n , int rev){
        if(n==0){
            return rev;
        }
        return reversedNumber(n/10, rev*10+(n%10));
    }
    static boolean isPalindrome(int n){
        int reversed = reversedNumber(n, 0);
        return n == reversed;
    }
    static int digitsCount(int count){
        if(count==0){
            return count;
        }
        return 1+digitsCount(count/10);
    }
    static int digitsSum(int d){
        if(d==0){
            return 0;
        }
        return (d%10)+digitsSum(d/10);
    }
    static String reverse(String str){
        if(str.length()==0){
            return str;
        }
        return reverse(str.substring(1))+(str.charAt(0));
    }
    static int power(int base ,int exponent){
        if(exponent==0){
            return 1;
        }
        base *= power(base,exponent-1);
        return base;
    }
    static int sum(int n){
        if(n==0){
            return 0 ;
        }
        n += sum(n-1);
        return n;
    }
    static void printN(int n){
        if(n==0){
            return ;
        }
        printN(n-1);
        System.out.println(n);
    }
    static int factorial(int n){
        if(n==0){
            return 1;
        }
        n *= factorial(n-1);
        return n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the number : ");
        // int n = sc.nextInt();
        // System.out.println("The factorial is : "+factorial(n));

        // printN(n);

        // System.out.println("Sum of "+n+" natural number : "+sum(n));

        // System.out.println(power(2,4));

        // String str = new String();
        // str = sc.nextLine();
        // System.out.println(reverse(str));

        // System.out.print("Enter the number : ");
        // int d = sc.nextInt();
        // System.out.println("Sum of all digits in number = "+digitsSum(d));
        
        //count the digites in number 
        // System.out.println("Enter the number : ");
        // int count = sc.nextInt();
        // System.out.println(digitsCount(count));

        // System.out.println("Enter the number to cheak is palindrome or not");
        // int number = sc.nextInt();
        // if(isPalindrome(number)){
        //     System.out.println("palindrome");
        // }else{
        //     System.out.println("not palindrome");
        // }

        // System.out.println("Enter the number to print the fibonacci series : ");
        // int n = sc.nextInt();
        // System.out.println(fibonacci(n, 0,1));

        sc.close();
    }
}


