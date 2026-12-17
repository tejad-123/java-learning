import java.util.Scanner;
public class Q9_EmployeeBonus {
    public static void main(String[] args) {
        // Calculate an employee's bonus based on years of service:
        // Up to 2 years: 5%
        // More than 2 and up to 5 years: 10%
        // More than 5 years: 15%
        // Take the salary and years of service as input and display the bonus and final salary.
        Scanner sc = new Scanner(System.in);
        System.out.print("Entert the Salary : ");
        int salary = sc.nextInt();
        System.out.print("Enter the service year : ");
        int year = sc.nextInt();
        if(year<=2){
            int a = salary*5/100;
            System.out.println("fanil salary = "+(a+salary));
        }else if(year>2 && year<=5){
            int a1 = salary*10/100;
            System.out.println("fanil salary = "+(a1+salary));
        }else{
            int a2 = salary*15/100;
            System.out.println("fanil salary = "+(a2+salary));
        }

        sc.close();
    }
}
