import java.util.Scanner;
public class question_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    // part = 1 ;
    int n;
    System.out.print("Enter the number : ");
    n = sc.nextInt();
    if(n%5==0 && n%11==0){
    System.out.println("The number is divisible by both 5 and 11 : "+n);
    }else{
        System.out.println("The Number is not divisible by both 5 and 11 : "+n);
    }

        sc.close();
    }
}
