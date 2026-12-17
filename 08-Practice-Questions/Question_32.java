import java.util.Scanner;

public class Question_32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Question = Write a program to find the greater of two numbers using if-else.
        int a , b ;
        System.out.print("Enter the number A : ");
        a = sc.nextInt();
        System.out.print("Enter the number B : ");
        b = sc.nextInt();

        if(a>b){
            System.out.println("The number "+a+" is Greater than the number "+b);
        }else if(a<b){
            System.out.println("The number "+b+" is Greater than the number "+a);
        }else{
            System.out.println("The number "+a+" is equal to number "+b);
        }
        sc.close();
    }
}
