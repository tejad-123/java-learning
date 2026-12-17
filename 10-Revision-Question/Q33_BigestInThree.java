import java.util.Scanner;
public class Q33_BigestInThree {
    // Create a method maxOfThree(int a, int b, int c) that returns the largest of three integers.
    static void BigInThree(int a,int b,int c){
        if(a>b&&a>c){
            System.out.println(a+" is big");
        }else if(b>a&&b>c){
            System.out.println(b+" is big");
    }else{
        System.out.println(c+" is big");
    }
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("entert the a,b and c");
        int a =  sc.nextInt();
        int b =  sc.nextInt();
        int c =  sc.nextInt();

        BigInThree(a, b, c);
        sc.close();
    }
}
