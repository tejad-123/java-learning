import java.text.DecimalFormat;
import java.util.Scanner;
public class calculater{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.###");
        double a , b , c ;
        char ch ;
        System.out.print("enter first number : ");
        a = sc.nextDouble();
        System.out.print("enter second number : ");
        b = sc.nextDouble();
        System.out.print("enter character + , - , * , / : ");
        ch = sc.next().charAt(0);
        switch(ch){
            case '+' : c = a + b ;
            System.out.print("Sum = " + df.format(c));
            break ;
            case '-' : c = a - b ;
            System.out.print("Minus : " + df.format(c));
            break;
            case '*' : c = a * b ;
            System.out.print("Multipal = " + df.format(c));
            break ;
            case '/' : c = a / b ;
            System.out.print("Divided = " + df.format(c));
            break ;
        }
        sc.close();
    }
}