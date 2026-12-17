import java.util.Scanner;
public class pyramid {
    public static void main(String[]args){
        int n , i , j ;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        n =sc.nextInt();
        for(i = 1 ; i <= n ; i++){
            for(j = 1 ; j <= n ; j++)
                System.out.print("");
            for(j = 1 ; j <= 2*i-1 ; j++)
                System.out.print("*");
            System.out.println();
            
        }
        sc.close();
    }
}
