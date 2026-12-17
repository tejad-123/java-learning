import java.util.Scanner;

public class Question_37 {
    public static void main(String[] args) {
        //Question = Write a program to determine whether a number is 
        // even or odd using if-else
        Scanner sc = new Scanner(System.in);
        
        int num ;
        System.out.println("Enter the number : ");
        num = sc.nextInt();
        if(num%2==0){
            System.out.println("the number is ' Even '");
        }else{
            System.out.println("The number is ' Odd '");
        }

        sc.close();
    }
}
