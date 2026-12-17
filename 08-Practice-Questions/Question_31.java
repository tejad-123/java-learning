import java.util.Scanner;

public class Question_31{
    public static void main(String[] args) {
        //Write a program to check whether a number is positive, negative, or zero.
        Scanner sc = new Scanner(System.in);
        int a;
        System.out.print("Enter the number : ");
        a = sc.nextInt();
        if(a>0){
            System.out.println("The number is positive : "+a);
        }
        else if(a==0){
        System.out.println("The number is zero : "+a);
        }
        else{
            System.out.println("The number is negative : "+a);
        }
        sc.close();
    }
}