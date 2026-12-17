import java.util.Scanner;
public class Question_36{
    public static void main(String[] args) {
        //Question = Write a program to check whether a character is a vowel or consonant.
        Scanner sc = new Scanner (System.in);

        char ch ;
        System.out.print("Enter the Character : ");
        ch = sc.next().charAt(0);
        if(ch=='a'|| ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U'){
            System.out.println("The character is vowel");
        }else{
            System.out.println("The character is consonant");
        }

        sc.close();
    }
}