import java.util.Scanner;
public class TJ_35_PracticeSet_7_recursion {
    //Question 9
    static float fahrenheit(float n){
        float f = (9/5f)*n +32;
        return f;
    }
    //Question 10
    static void iterative(int n ){
        while(n>=0){
            System.out.println("3");
            n--;
        }
        return ;
    }
    //Question 7
    static void repeat4(int n){
        if(n==0)return ;
        System.out.println("4");
        repeat4(n-1);
        return ;
    }
    //Question 6
    static int avg(int a,int b, int c){
        int Avg = (a+b+c)/3;
        return Avg;
    }
    //Question 5
    static int fibonacci(int n,int First,int second){// Fibonacci number is the sum of first two number
        if(n==0)return First;
        int sum = First + second;
        return fibonacci(n-1,second,sum);
    }
    //Question 3
    static int sumN(int n){
        if(n==0)return 0;
        return n += sumN(n-1);
    }
    //Question 2 - 4
    static void pattern(int n){
        if(n==0)return ;
        pattern(n-1);
        System.out.print(" * ");
        return;
    }
    static void pattern2(int n){
        if(n==0)return;
        //pattern2(n-1);//Question 4
        pattern(n);
        System.out.println();
        pattern2(n-1);
    }
    //Question 1
    static void multiplication(int n,int num){
        if(n==0)return ;
        multiplication(n-1,num);
        System.out.println(num+" x "+n+" = "+num*n);
        return ;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
//        int num1 = sc.nextInt();
//        int num2 = sc.nextInt();
//        multiplication(10,num);
        pattern2(num);
//        System.out.println(sumN(num));
//        System.out.println(fibonacci(num,0,1));
//        System.out.println("avg is : "+avg(num,num1,num2));
//        repeat4(num);
//        iterative(num);
//        System.out.println(fahrenheit(num));

        sc.close();
    }
}
