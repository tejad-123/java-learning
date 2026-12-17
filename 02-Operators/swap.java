import java.util.Scanner;
public class swap {  
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number 1 :");
        int a = sc.nextInt();
        System.out.println("enter the number 2 : ");
        int b = sc.nextInt();
        a = a + b ;
        b = a - b ;
        a = a - b ;
        System.out.println("number 1 : ");
        System.out.println(a);
        System.out.println("number 2 : ");
        System.out.println(b);
        sc.close();
    }
    
}
