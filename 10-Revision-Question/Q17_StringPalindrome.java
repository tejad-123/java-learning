import java.util.Scanner;
public class Q17_StringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Check whether a string is a palindrome. For example, madam is a palindrome, but hello is not.

        System.out.println("Enter the String check Palindrom: ");
        String str = sc.nextLine();
        String name = "";


        for(int i=str.length()-1;i>=0;i--){
            name += str.charAt(i);
        }

        if(str.equals(name)){
            System.out.println("Palindrome");
        }else{
            System.out.println("not Palindrome");
        }


        sc.close();
    }
}
