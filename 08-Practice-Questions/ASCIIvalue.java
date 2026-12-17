import java.util.Scanner;

public class ASCIIvalue{
    public static void main(String[] args) {
        char ch ;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your charcter : ");
        ch = sc.next().charAt(0);
        int ASCII = ch ;
        System.out.println("ASCII value : "+ASCII);
        sc.close();
    }
}