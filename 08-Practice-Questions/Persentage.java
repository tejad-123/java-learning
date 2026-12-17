import java.util.Scanner;
public class Persentage {
    public static void main(String[] args) {
        /*Write a program to calculate the percentage of marks obtained in 
        five subjects.*/
        Scanner sc = new Scanner(System.in);
        System.out.println("Ente the five subject marks");
        System.out.print("Maths : ");
        double m = sc.nextDouble();
        System.out.print("Physics : ");
        double p = sc.nextDouble();
        System.out.print("Chemistry : ");
        double c = sc.nextDouble();
        System.out.print("Hind : ");
        double h = sc.nextDouble();
        System.out.print("English : ");
        double e = sc.nextDouble();

        double persentage = (m+p+c+h+e)/5;
        System.out.println("The Persentage is : "+persentage+"%");

        sc.close();

    }
}
