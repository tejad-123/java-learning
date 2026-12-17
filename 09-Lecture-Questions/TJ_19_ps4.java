import java.util.Scanner;
public class TJ_19_ps4 {
    static void main(String[] args) {
        // question 1
// In this question this equal sing is for assign the value
//        int a = 10;
//        if (a = 11)

        // Question 2
//        byte m1,m2,m3;
        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the number Physics : ");
//        m1 = sc.nextByte();
//        System.out.print("Enter the number Chemistry : ");
//        m2 = sc.nextByte();
//        System.out.print("Enter the number Mathematics : ");
//        m3 = sc.nextByte();
//        float avg = (m1+m2+m3)/3.0f;
//        System.out.println("Your over all percentage is : "+avg);
//        if(avg>=40 && m1>=33 && m2>=33 && m3>=33){
//            System.out.println("Congratulation , you have been promoted");
//        }
//        else{
//            System.out.println("Sorry , You have not been promoted! Please try again");
//        }

//        Question 3

        float tax = 0;
        System.out.print("Enter the your Income in Lack per annum : ");
        int income;
        income = sc.nextInt();
        if (income <= 250000) {
            tax = tax + 0;
        }
        else if (income > 250000 && income <= 500000) {
            tax = tax + 0.05f * (income - 250000f);
            System.out.println("The tax : "+tax);
        }
        else if (income > 500000 && income <= 1000000) {
            tax = tax + 0.05f * (500000 - 250000);
            tax = tax + 0.2f * (income - 500000);
            System.out.println("The tax :"+tax);
        }
        else if (income < 1000000) {
            tax = tax + 0.05f * (500000f - 250000f);
            tax = tax + 0.2f * (1000000 - 500000f);
            tax = tax + 0.3f * (income - 1000000);
            System.out.println("The tax : "+tax);
        }

        sc.close();
    }
}