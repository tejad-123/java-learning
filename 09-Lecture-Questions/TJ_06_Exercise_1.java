import java.util.Scanner;
public class TJ_06_Exercise_1 {
    public static void main(String[]args) {
//        Exercise 1
        Scanner sc = new Scanner(System.in);
        System.out.print("Total number = ");
        float T = sc.nextFloat();
        System.out.print("Number Sub 1 = ");
        float n1 = sc.nextFloat();
        System.out.print("Number Sub 2 = ");
        float n2 = sc.nextFloat();
        System.out.print("Number Sub 3 = ");
        float n3 = sc.nextFloat();
        System.out.print("Number Sub 4 = ");
        float n4 = sc.nextFloat();
        System.out.print("Number Sub 5 = ");
        float n5 = sc.nextFloat();
        float per =((n1+n2+n3+n4+n5)*100)/(T*5);
        System.out.print("The Percentage is = ");
        System.out.println(per+"%");

        sc.close();
    }
}
