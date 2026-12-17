import java.util.Scanner;

public class Star {
    static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.print("Enter the numbwr : ");

        int n = Sc.nextInt();

        for(int i=0;i<=n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(" ");
            }
            for(int a=n;a>=i;a--){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=0;i<=n;i++){
            for(int j=n;j>=i;j--){
                System.out.print(" ");
            }
            for(int a=0;a<=i;a++){
                System.out.print("* ");
            }
            System.out.println("");
        }
        
        Sc.close();
    }
}
