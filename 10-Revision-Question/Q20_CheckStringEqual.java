import java.util.Scanner;
public class Q20_CheckStringEqual{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take two strings as input and check whether they are equal, ignoring differences in uppercase and lowercase.

        System.out.println("enter the first String : ");
        String str = sc.nextLine();
        System.out.println("enter the second String : ");
        String st = sc.nextLine();

        if(str.equalsIgnoreCase(st)){
            System.out.println("Equal");
        }else{
            System.out.println("not equal");
        }

        sc.close();
    }
}