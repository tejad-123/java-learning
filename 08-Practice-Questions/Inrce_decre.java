import java.util.Scanner;
public class Inrce_decre {
    public static void main(String[] args) {
        System.out.println("Increment and decrement the number by one");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        double n = sc.nextDouble();
        System.out.println("increase by one : "+(++n));
        System.out.println("decrease by one : "+(n-=2));
        sc.close();
    }
}
