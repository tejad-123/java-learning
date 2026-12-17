import java.util.Scanner;
public class Revision_Class_1{
    static int palindrom(int n,int rev){
        if(n==0)return rev;
        return palindrom(n, rev);
    }
    static int digitesSum(int n ,int sum){
        if(n==0)return sum;
        return digitesSum(n/10,sum+n%10);
    }
    static int digites(long n,int count){
        if(n==0)return count;
        return digites(n/10, count+1);
    }
    static int factorial(int n){
        if(n==0)return 1;
        return n*factorial(n-1);
    }
    static int avg(int a,int b,int c){
        return (a+b+c)/3;
    }
    static int sum(int a,int b){
        return a+b;
    }
    static void greet(){
        System.out.println("Hi, Tejas how are doing");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Question = 1
        // int a = 45;
        // int b = 75;
        // int c = 85;
        // System.out.println(a+b+c);

        //Question = 2
        // System.out.println("Calculate the Simple intrest");
        // System.out.println("Enter the principal,rate,time");
        // int principal = sc.nextInt();
        // int rate = sc.nextInt();
        // int time = sc.nextInt();
        // System.out.println("The SP is = "+(principal*rate*time)/100);

        // Question = 3
        // System.out.println("Ente the word : ");
        // String str = sc.nextLine();
        // int count = 0;
        // for(int i = 0;str.length()-1>=i;i++){
        //     if(str.charAt(i)=='A' || str.charAt(i)=='a'){
        //         count = count + 1;
        //     }else if(str.charAt(i)=='E' || str.charAt(i)=='e'){
        //         count = count + 1;
        //     }else if(str.charAt(i)=='I' || str.charAt(i)=='i'){
        //         count = count + 1;
        //     }else if(str.charAt(i)=='O' || str.charAt(i)=='o'){
        //         count = count + 1;
        //     }else if(str.charAt(i)=='U' || str.charAt(i)=='u'){
        //         count = count + 1;
        //     }
        // }
        // System.out.println(count);

        // Question = 4
        // System.out.println("Enter the charcter : ");
        // String str = sc.nextLine();
        // System.out.print("Enter the charcter : ");
        // char ch = sc.next().charAt(0);
        // int count = 0;
        // for(int i = 0;str.length()-1>=i;i++){
        //     if(str.charAt(i)== ch ){
        //         count = count + 1;
        //     }
        // }
        // System.out.println(count);

        // Question = 5
        // System.out.println("check two string is equale or not");
        // System.out.println("frist string = ");
        // String str1 = sc.next();
        // System.out.println("second String = ");
        // String str2 = sc.next();
        // if(str1.equalsIgnoreCase(str2)){
        //     System.out.println("The String is equal");
        // }else{
        //     System.out.println("string is not equale");
        // }

        // Question 6
        // System.out.println("Enter the number : ");
        // int n = sc.nextInt();
        // System.out.println(n%2==0?"even":"odd");

        // Question 7
        // System.out.println("print the even number in 1 to 100");
        // for(int i = 0 ; 100>=i;i++){
        //     if(i%2==0){
        //         System.out.println(i);
        //     }
        // }

        // Question 8
        // System.out.println("Enter the number : ");
        // int n = sc.nextInt();
        // int b = 0;
        // while(n>0){
        //     int a = n%10;
        //     n = n/10;
        //     b = b+a;
        // }
        // System.out.println(b);

        // Question 9
        // greet();

        // Question 10
        // System.out.println(sum(3,5));

        // Question 11
        // System.out.println("the avg is "+avg(3, 6, 9));

        // Question 12
        // System.out.println(factorial(5));

        // Question 13
        // long n = sc.nextLong();
        // System.out.println(digites(n,0));

        // Question 14
        // System.out.println(digitesSum(1234567, 0));

        // Question 15

        sc.close();
    }
}