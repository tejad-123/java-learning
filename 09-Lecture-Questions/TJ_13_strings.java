import java.util.Scanner;
public class TJ_13_strings {
    static void main(String[] args) {
       // String name = new String("Tejas");
//        String name = "Tejas";
//        System.out.print("The name is : ");
//        System.out.print(name);
        int a = 6 ;
        float b = 5.6454f;
        System.out.printf("The value of a is %d and value of %8.2f\n",a,b);
//        System.out.format("the value of a is %d and value of b is %f",a,b);
        Scanner sc = new Scanner(System.in);
        String st = sc.next();
   //    String st = sc.nextLine();
        System.out.println(st);
        sc.close();
    }
}
