import java.util.Scanner;

public class Question_34 {
    public static void main(String[] args) {
        //Question = Write a program to check whether a year is a leap year.

        Scanner sc = new Scanner(System.in);
        int year ;
        System.out.print("Enter the Year : ");
        year = sc.nextInt();
        if(year%400==0 && year%4==0){
            System.out.println("The year is given is leep year : "+year);
        }else{
            System.out.println("the year is given is not the leep year : "+year);
        }
        sc.close();
    }
}
