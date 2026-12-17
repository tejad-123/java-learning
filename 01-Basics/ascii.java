import java.util.Scanner;
public class ascii {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.println("enter the singal character : ");
        char ch = input.next().charAt(0);
        int ascii = (int) ch;
        System.out.println("the ASCII value of '"+ ch +"' is : "+ ascii);
        input.close();
    }
    
}
