import java.util.Scanner;
public class TJ_18_else_if {
    static void main(String[] args) {
        String var = "Tejas";
        switch (var) {
            case "Tejas" ->{
                System.out.println("You are going to become an Adult! ");
                System.out.println("You are going to become an Adult! ");
                System.out.println("You are going to become an Adult! ");
                System.out.println("You are going to become an Adult! ");
            }
            case "Shubham" -> System.out.println("You are going to join a job!! ");
            case "Harry" -> System.out.println("You are going to get retired! ");
            default -> System.out.println("Enjoy your life!");
        }
        System.out.println("Thanks for using my java code! ");






        Scanner sc = new Scanner(System.in);
        /*
        int age;
        System.out.println("Enter the age : ");
        age = sc.nextInt();
        if(age>56){
            System.out.println("You are experienced! ");
        }
        else if(age>46){
            System.out.println("You are semi-experienced! ");
        }
        else if(age>36){
            System.out.println("You are semi-semi-experienced! ");
        }
        else{
            System.out.println("you are not experienced! ");
        }
        if(age>2){
            System.out.println("You are not baby!");
        }
         */
        sc.close();
    }
}
