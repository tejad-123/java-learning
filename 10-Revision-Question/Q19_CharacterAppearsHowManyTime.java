import java.util.Scanner;
public class Q19_CharacterAppearsHowManyTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take a string and a character as input. Count how many times that character appears in the string.

        while(true){
        System.out.println("Enter the sentence:");
        String sentance = sc.nextLine();
        char ch = sc.next().charAt(0);
        sc.nextLine();
        int count = 0;

        for(int i=0;sentance.length()-1>=i;i++){
            if(sentance.charAt(i)==ch){
                count = count + 1;
                continue; 
            }
        }
        System.out.println(count);

        System.out.println("you want to continue (y/n) : ");
        char choice = sc.next().charAt(0);
        sc.nextLine();
        if(choice == 'n'){
            break;
        }
    }


        sc.close();
    }
}
