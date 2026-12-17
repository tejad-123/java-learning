import java.util.Scanner;
public class TJ_22_ch4_do_while {
    static void main(String[] args) {
//        int a = 10;
//        while(a<5){
//            System.out.println(a);
//            a++;
//
//        int b = 0;
//        do{
//            System.out.println(b);
//            b++;
//        }while(b<5);
        int a = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");

        do{
            System.out.println(a);
            a++;
        }while(a<=45);

        sc.close();
    }
}
