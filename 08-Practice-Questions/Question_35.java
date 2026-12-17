import java.util.Scanner;

public class Question_35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        //Question = Write a program to assign grades based on marks:
        //90–100: A
        //80–89: B
        //70–79: C
        //Below 70: D

        int ph , mth ,ch , eng , hin ;
        System.out.println("Enter marks");
        System.out.print("Physics : ");
        ph = sc.nextInt();
        System.out.print("Maths : ");
        mth = sc.nextInt();
        System.out.print("Chamistry : ");
        ch = sc.nextInt();
        System.out.print("English : ");
        eng = sc.nextInt();
        System.out.print("Hindi : ");
        hin = sc.nextInt();

        float avg = (ph+mth+ch+eng+hin)/5f ;

        if(avg>90 && avg<100){
            System.out.println(+avg+" : Grade A");
        }else if(avg>80 && avg<89){
            System.out.println(+avg+" : Grade B");
        }else if(avg>70 && avg<79){
            System.out.println(+avg+" : Grade C");
        }else{
            System.out.println(+avg+" : Grade D");
        }
        sc.close();
    }
}
