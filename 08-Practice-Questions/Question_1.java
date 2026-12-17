import java.util.Scanner;

public class Question_1{
    public static void main(String[] args) {

        String name;
        int age ;
        String city;
        Scanner sc = new Scanner(System.in);
        System.out.print("Name : ");
        name = sc.nextLine();
        System.out.print("Age : ");
        age = sc.nextInt();
        sc.nextLine();
        System.out.print("city : ");
        city = sc.nextLine();
        

        System.out.println("Student Name : "+name);
        System.out.println("Student Age : "+age);
        System.out.println("Student Address : "+city);

        sc.close();
    }
}