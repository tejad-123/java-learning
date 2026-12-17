import java.util.Scanner;
public class TJ_23_ch4_for_loop {
    static void main(String[] args) {
//        for (int i=1; i<=10;i++) {
//            System.out.println(i);
//        }

        // 2n = Even Number = 0, 2, 4, 6, 8
        // 2n+1 = Odd Number = 1, 3, 5, 7, 9
        Scanner sc = new Scanner(System.in);
        int n ;
        System.out.print("Enter the number : ");
        n = sc.nextInt();
//        for(int i = 0 ;i<n ;i++){
//            System.out.println(i*2+1);

//        for(int i = 5 ; i!=0 ;i--){
//            System.out.print(" "+i);


        for(int i = n; i>0; i--) {
            System.out.println(i);
        }
        sc.close();
    }
}
