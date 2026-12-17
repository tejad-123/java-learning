import java.util.Scanner;
public class Q16_ReverseString{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // Take a string as input and reverse it without using StringBuilder.reverse().

        System.out.println("Enter the name: ");
        String name = sc.nextLine();

        for(int i=name.length()-1;i>=0;i--){
            System.out.print(name.charAt(i));
        }


        sc.close();
    }
}