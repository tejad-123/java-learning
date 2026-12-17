import java.util.Scanner;
public class Question_61_70 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Question 61
        // System.out.println("Enter the number to check the number is multipel of 10 or not : ");
        // int n = sc.nextInt();
        // if(n%10==0){
        //     System.out.println("Yes, the Number is multiple of 10 ");
        // }else{
        //     System.out.println("The number is not a multiple of 10");
        // }

        // Question 62
        // System.out.println("Calculate the profite or lose");
        // System.out.print("Enter cost price : ");
        // float cp =sc.nextFloat();
        // System.out.print("Enter Selling Price : ");
        // float sp = sc.nextFloat();
        // if(sp>cp){
        //     float p = ((sp-cp)/cp)*100;
        //     System.out.println("profit : "+p+"%");
        // }else{
        //     float l = ((cp-sp)/cp)*100;
        //     System.out.println("Lose : "+l+"%");
        // }

        // Question 63
        // System.out.println("Calculate the electricity bill");
        // System.out.print("Enter the unite : ");
        // double unit = sc.nextInt();
        // double slabe1 = 0;
        // double slabe2 = 0;
        // double slabe3 = 0;
        // if(unit<=100){
        //     slabe1 = unit * 3.5;
        // }
        // else if(unit<=200){
        //     slabe1 = 100 * 3.5;
        //     unit = unit - 100 ;
        //     slabe2 = unit*5;
        // }
        // else{
        //     slabe1 = 100 * 3.5;
        //     slabe2 = 100 * 5;
        //     unit = unit - 200;
        //     slabe3 = unit * 6.5;
        // }
        // double sum = slabe1 + slabe2 + slabe3;
        // System.out.println("The energy charge is : "+sum);
        // double fc = 100 + sum;
        // System.out.println("Fixed Charge 100 = "+fc);
        // double ed = 30 + fc ;
        // System.out.println("Electricity Duty 30 = "+ed);
        // System.out.println("Electricity bill is = "+ed);

        //Question 64
        // System.out.println("Calculate the BMI (Body Mass Index)");
        // System.out.println("Enter the weight(kg) : ");
        // float kg = sc.nextFloat();
        // System.out.println("Enter the hieght(m) : ");
        // float hig = sc.nextFloat();
        // float bmi = kg/(hig*hig);
        // System.out.println("The BMI : "+bmi);

        // Question 65
        // System.out.println("Calculate the speed of vehicle");
        // System.out.println("Enter the Distance : ");
        // float dis = sc.nextFloat();
        // System.out.println("Enter the Time : ");
        // float time = sc.nextFloat();
        // System.out.println("The speed is : "+(dis/time)+"km/h");

        //Question 66
        // System.out.println("Check if Two Number are equal or not");
        // System.out.println("Enter number A : ");
        // double A = sc.nextDouble();
        // System.out.println("Enter number B : ");
        // double B = sc.nextDouble();
        // if(A==B){
        //     System.out.println("The number are Equal");
        // }
        // else{
        //     System.out.println("The number are not equal");}

        //Question 67
        // boolean a = true;
        // boolean b = false;
        // System.out.println(a && b);
        // System.out.println(a || b);
        // System.out.println(!a);
        
        //Question 68
        // System.out.println("Enter the two number to check which one is big");
        // System.out.print("A = ");
        // int a = sc.nextInt();
        // System.out.print("B = ");
        // int b = sc.nextInt();
        // int c = (a > b )? a : b  ;
        // System.out.println(c+" is big");

        //Qustion 69
        // System.out.println("Add to 10% in the total cost");
        // System.out.print("Enter the cost : ");
        // float cost = sc.nextFloat();
        // float ten = cost*(10/100f);
        // System.out.println("The total cost after the 10% : "+(cost+ten));

        // Question 70
        // System.out.println("Calculate the GST ");
        // System.out.print("Enter the price : ");
        // float price = sc.nextFloat();
        // float gst = price * (18/100f);
        // System.out.println("The price is after the add GST : "+(price+gst));

        sc.close();
    }
}
