import java.util.Scanner;
public class Question_41_50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Queston = 41
        /*for(int i=1;i<=10;i++){
            System.out.println(i);
        }*/

        //Question = 42
        /*int a = 10;
        while(a>=1){
            System.out.println(a);
            a--;
        }*/
        //Qoestion = 43
        /* 
        int b = 0;
        for(int i = 1;i<=100;i++){
            b = b + i ;
        }
        System.out.println("The sum is first 100 natural no. = "+b);
        */

        //Question = 44 
        /* 
        int  n ;
        System.out.print("Enter the Number That table you want : ");
        n = sc.nextInt();
        for(int i = 1 ; i<=10 ; i++){
            System.out.println(+n+" x "+i+" = "+(n*i));
        }
            */
        //Question = 45
        /* 
        int N;
        int c = 0;
        System.out.print("Enter the number to count the digits : ");
        N = sc.nextInt();
        while(N>0){
        N = N/10;
        c++;
        }
        System.out.println(c);
        */

        //Question = 46
        /* 
        int n ;
        int a = 1;
        System.out.print("Enter the number : ");
        n = sc.nextInt();
        for(int i = n ; i>=1 ;i--){
            a = i*a;
        }
        System.out.println(a);
        */
        
        //Question = 47
        //part =1
        /* 
        for(int i = 1 ; i<=50;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }*/
        //part = 2
        /* 
        int i = 1;
        while(i<=50){
            if(i%2==0){
                System.out.println(i);
            }
            i++;
        }
*/
        //Question = 48
        //part = 1
        /* 
        for(int i = 1 ; i<=50;i++){
            if(i%2!=0){
                System.out.println(i);
            }
        }
        */
        /*
        int i = 1;
        while(i<=50){
            if(i%2!=0){
                System.out.println(i);
            }
            i++;
        }
         */

        //Question = 49
        /* 
        for(int i=1;i<=5;++i){
            for(int k=1;k<=5-i;++k){
                System.out.print(" ");
            }
                for(int j=1;j<=i;++j){
                    System.out.print("*");
                    System.out.print(" ");
            }
                    System.out.println("");
    }
*/
// Question = 50 Write a program that uses break to stop printing numbers when it reaches 20
//  and uses continue to skip multiples of 3.
//part = 1
        /* 
        for(int i=1;i<50;i++){
            if(i%3==0){
                continue;
            }
            System.out.println(i);
            if(i==20){
                break;
            }
        }
            */
        //part = 2
        /* 
        int i = 1;
        while(i<50){
            i++;
            if(i%3==0){
                continue;
            }
            System.out.println(i);
            if(i==20){
                break;
            }
        }
            */

        sc.close();
    }
}
