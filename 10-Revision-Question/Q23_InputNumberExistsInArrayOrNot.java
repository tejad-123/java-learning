import java.util.Scanner;
public class Q23_InputNumberExistsInArrayOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Take an array and a target number as input. Find whether the target exists in the array and print its index if found.
        while(true){
        int[] arr = {12,23,45,32,45,56,21};
        System.out.println("Give the number to check : ");
        int number = sc.nextInt();

        boolean isExiete = false;

        for(int element : arr){
            if(element == number){
                isExiete = true;
            }
        }
        if(isExiete){
            System.out.println("It Exists");
        }else{
            System.out.println("Not Exists");
        }

        System.out.println("you want to continue (y/n)");
        char ch = sc.next().charAt(0);
        if(ch == 'n'){
            break;
        }
    }

        sc.close();
    }
}
