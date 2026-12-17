import java.util.Scanner;
import java.util.Random;


public class Randomgame {
    public static void main(String[] args) {
        System.out.println("Rock,Paper,Scissor Game");
        System.out.print(" Enter 0 for Rock / 1 for Paper /2 for Scissor : ");
        Scanner sc = new Scanner(System.in);
        int Rock = 0 ;
        int Paper = 1;
        int Scissor = 2;
        int number = sc.nextInt();
        Random random = new Random();
        int choice = random.nextInt(3);
        System.out.println("Computer choice : "+choice);
        if(choice == 0 && number == 0){
            System.out.println("Tii");
        }
        else if (choice == 0 && number == 1){
            System.out.println("You win");
        }
        else if(choice == 0 && number == 2){
            System.out.println("You loss");
        }
        else if(choice == 1 && number == 0){
            System.out.println("You loss");
        }
        else if(choice == 1 && number == 1){
            System.out.println("Tii");
        }
        else if(choice == 1 && number == 2){
            System.out.println("You win");
        }
        else if(choice == 2 && number == 2){
            System.out.println("Tii");
        }
        else if(choice == 2 && number == 1){
            System.out.println("You loss");
        }
        else if(choice == 2 && number == 0){
            System.out.println("You win");
        }
        sc.close();
    }
    
    
}
