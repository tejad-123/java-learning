import java.util.Scanner;
public class CompoundInterest{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Calculate the compound interest");
        System.out.print("Enter the Principal : ");
        int p = sc.nextInt();
        System.out.println("Enter the Rate : ");
        double r = sc.nextDouble();
        System.out.println("Enter the time in year : ");
        double t = sc.nextDouble();
        double a = 1+r/100;
        // this is for power 
        double T = Math.pow(a,t);
        double P = T*p;
        // this is for Round figure the number 
        System.out.printf("Total amount : "+"%2f\n",P);
        System.out.printf("Total interest : "+"%2f\n",P-p);
        sc.close();
    }
}