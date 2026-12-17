import java.util.Scanner;
public class fibonacci {
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int n , a = 0 , b = 1 , c , i;
    System.out.print("enter the number : ");
    n = sc.nextInt();
    for(i = 1 ; i <= n ; i++){
        System.out.println(a);
        c = a + b ;
        a = b ;
        b = c ;
    }
    sc.close();
    }
    
}
