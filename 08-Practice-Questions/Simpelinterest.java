import java.util.Scanner;
public class Simpelinterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Calculate Simple interest");
        System.out.print("Enter the Principal : ");
        int p = sc.nextInt();
        System.out.print("Enter the Rate : ");
        double r = sc.nextDouble();
        System.out.print("Enter the Time in year : ");
        double t = sc.nextDouble();
        double calcu = p*(r/100)*t;
        System.out.println("Interest : "+calcu);
        System.out.println("Total amount : "+(p+calcu));
        sc.close();
    }
}


