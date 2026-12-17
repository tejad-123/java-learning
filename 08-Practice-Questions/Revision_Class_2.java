import java.util.Scanner;
class car{
    String brand;
    String model;
    int price;
    public void cardetail(){
        System.out.println(brand);
        System.out.println(model);
        System.out.println(price);
    }
}

class student{
    String name;
    int age;
    int marks;
    public void studentDetail(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
    }
}
public class Revision_Class_2 {
    // static void primeNumber(int n){
    //     if(n%n==0||n%3==0||n%2==0){
            
    //     }
    // }
    static void Largestnumber(){
        int[] n = {23,45,43,102,32,78,56,99};
        int a = 0;
        for(int element : n){
            if(a<=element){
                a = element;
            }
        }
        System.out.println(a);

    }
    static void arraycheck(int n){
        int[] a ={22,34,56,78,96,35};
        boolean arrayIs = false;
        for(int element : a){
            if(n==element){
                arrayIs = true ;
            }
        }
        if(arrayIs == true){
            System.out.println("yes");
        }else{
            System.out.println("not");
        }
    }
    static void checkvowels(String n){
        int count = 0;
        for(int i = 0;n.length()-1>=i;i++){
            if(n.charAt(i)=='A'|| n.charAt(i)=='a'){
                count = count + 1;
            }else if(n.charAt(i)=='e'|| n.charAt(i)=='E'){
                count = count +1;
            }else if(n.charAt(i)=='i'|| n.charAt(i)=='I'){
                count = count + 1;
            }else if(n.charAt(i)=='O'|| n.charAt(i)=='o'){
                count = count + 1;
            }else if(n.charAt(i)=='u'|| n.charAt(i)=='U'){
                count = count + 1;
            }
        }
        System.out.println(count);
    }
    static void sumofdigites(int n){
        int a = 0;
        while(n>0){
            a = a+n%10;
            n = n/10;
        }
        System.out.println(a);
    }
    static void Digiterevers(int n){
        int a = 0;
        // int b = n;
        while(n>0){
            a = a*10+n%10;
            n = n/10;
        }
        System.out.println(a);
    }
    static void Print_1_to_100(int n){
        for(int i = 0;i<=n;i++){
            if(i%2==0){
            System.out.println(i);
            }
        }
    }
    static int character(String str,char n){
        int count = 0;
        for(int i = 0;str.length()-1>=i;i++){
            if(str.charAt(i)==n){
                count = count + 1;
            }
        }
        return count;
    }
    static int vobel(String str){
        int count = 0;
        for(int i = str.length()-1;i>=0;i--){
            if(str.charAt(i)=='a'||str.charAt(i)=='A'){
                count = count + 1;
            }
            else if(str.charAt(i)=='e'||str.charAt(i)=='E'){
                count = count + 1;
            }
            else if(str.charAt(i)=='i'||str.charAt(i)=='I'){
                count = count + 1;
            }
            else if(str.charAt(i)=='o'||str.charAt(i)=='O'){
                count = count + 1;
            }
            else if(str.charAt(i)=='u'||str.charAt(i)=='U'){
                count = count + 1;
            }
        }
        return count;
    }
    static int sum(int a,int b,int c){
        return a+b+c;
    }
    static int simpleIntrest(int amount ,int year ,int rate){
        return (amount*year*rate)/100;
    }
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // Question 1
        // System.out.println("Enter the product price");
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int c = sc.nextInt();
        // System.out.println(sum(a,b,c));

        // Question 2
        // System.out.println("Enter the Amount , year and rate");
        // int amount = sc.nextInt();
        // int year = sc.nextInt();
        // int rate = sc.nextInt();
        // System.out.println(simpleIntrest(amount, year, rate));

        // Question 3 , Question 4
        // System.out.print("Enter the char : ");
        // String str = sc.nextLine();
        // System.out.print("enter the char : ");
        // char n = sc.next().charAt(0);
        // System.out.println(vobel(str));
        // System.out.println(character(str, n));

        // Question 5
        // Print_1_to_100(100);

        // Question 6
        // Digiterevers(12345);

        // Question 7
        // sumofdigites(12345);

        // Question 8
        // checkvowels("tejas jadon");

        // Question 9
        // arraycheck(n);

        // Question 10
        // Largestnumber();

    //     // Question 11
    //     for(int i=1;n>=i;i++){
    //     if(i!=2 &&i!=3 && i!=5 &&(i%3==0||i%2==0 || i%5==0)){
    //         continue;
    //         // break;
    //     }else{
    //     System.out.println(i);
    //     }
    // }

    // Question 
    // int[] arr = {22, 43, 56, 43, 67, 11};
    // int a = 0;
    // for(int element : arr){
    //     if(element>a){
    //         a = element;
    //     }
    // }
    // System.out.println(a);

    // Question 
    // student st = new student();
    // st.name = "tejas jadon";
    // st.age = 21;
    // st.marks = 99;
    // st.studentDetail();
    // student st1 = new student();
    // st1.name = "Dron pratap";
    // st1.age = 21;
    // st1.marks = 100;
    // st1.studentDetail();

    // Question
    car c = new car();
    c.brand = "tata";
    c.model = "Nexon";
    c.price = 800000;
    c.cardetail();
        
        sc.close();
    }
}
