import java.util.Scanner;
public class Question_38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Question = Write a program to create a simple calculator
        //  using switch.       
        int a,b ;
        char ch;
        System.out.println("Enter the number ");
        a = sc.nextInt();
        ch = sc.next().charAt(0);
        b = sc.nextInt();
        System.out.println(+a+" "+ch+" "+b);


        switch(ch){
            case '+' :System.out.println(a+b);
            break ;
            case '-' :System.out.println(a-b);
            break ;
            case '*' : System.out.println(a*b);
            break ;
            case '/' :System.out.println(a/b);
            break ;
            case '%' : System.out.println(a%b);
            break ;
            default:System.out.println("invaid sign");
            break ;
        }

        sc.close();

    }
}
