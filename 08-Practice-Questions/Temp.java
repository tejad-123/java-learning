import java.util.Scanner;

public class Temp {
    public static void main(String[] args) {
        System.out.println("Convert Temperature from Celsius to fahrenheit");
        float c;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Celsius : ");
        c = sc.nextFloat();
        System.out.println("Fahrenheit is : "+(c*1.8+32));
        sc.close();

    }
}
