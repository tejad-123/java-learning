import java.util.Scanner;
public class calculate2 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double a , b , c ;
        char ch ;
        System.out.println("enter the number");
        System.out.print("first : ");
        a = sc.nextDouble();
        System.out.print("second : ");
        b = sc.nextDouble();
        System.out.print("enter character , + , - , * , /  : ");
        ch = sc.next().charAt(0);
        switch(ch){
            case '+' : c = a + b ;
            if(c == (int)c){
                System.out.println("sum : "+ (int)c);
            }else{
                System.out.println("sum : " +c);
            }
            break ;
            case '-' : c = a - b ;
            if(c == (int)c){
                System.out.println("minus : " +(int)c );
            }else{
                System.out.println("minus : " +c );
            }
            break ;
            case '*' : c = a * b ;
            if(c == (int)c){
                System.out.println("Multipal : " +(int)c );
            }else{
                System.out.println("Multipal : " +c );
            }
            break ;
            case '/' : c = a / b ;
            if(c == (int)c){
                System.out.println("Divided : " +(int)c );
            }else{
                System.out.println("Divided : " +c );
            }
            break ;
        }
        sc.close();
    }
}
