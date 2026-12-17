import java.util.Scanner;
public class Arraypractice_Question {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Question 1 = Create an array of 5 float and Calculate their sum.
        /* 
        float[] sum ={5,6,7,3,2};
        float sum1 = 0;
        for(float element : sum){
            sum1 = sum1+element;
        }
        System.out.println(sum1);
        */

        //Question = Write a program to find out whether a gaiven 
        // integer is present in an array or not.
        //part = 1
        /* 
        int[] num = {23,43,65,67,87};
        int num1 = 56;
        int i;
        for( i = 0 ;i<num.length;i++){
            if(num1==num[i]){
            System.out.println("it present");
            break;
            }
        }
        if(i==num.length){
                System.out.println("it not present");
            }
                */
        //part = 2
        /* 
        int[] num = {22,43,56,43,67,11};
        System.out.println("Enter The number : ");
        int num1 = sc.nextInt();
        boolean num2 = false;
        for(int num3 : num){
            if(num1==num3){
                num2 = true;
                break;
            }
        }
        if(num2==true){
            System.out.println("It is present in arrays ");
        }else{
            System.out.println("It is not present in Arrays");
        }
        */

        //Question = 3 
        // This all marks in physics
        /* 
        int[] marks={35,45,67,64,78};
        int num = 0;
        for(int marks1 : marks){
            num += marks1;
           // System.out.println(num);
        }
        int avg = num/marks.length;
        System.out.println("The avg of Physics marks : "+avg);
        */

        //Questin = 4
        /* 
        int[][] flat1 = {{2,3,4,},{5,6,7}};
        int[][] flat2 = {{11,12,13},{15,16,17}};
        int[][] result = {{0,0,0},{0,0,0}};
        for(int i = 0;i<flat1.length;i++){
            for(int j=0;j<flat1[i].length;j++){
                result[i][j] = flat1[i][j]+flat2[i][j];
                System.out.print(" "+result[i][j]);
            }
            System.out.println("");
        }
        */

        //Question = 5
        /* 
        int[] num = {1,2,3,4,5,6,7};
        for(int i=num.length-1;i>=0;i--){
            System.out.println(num[i]);
        }*/

        //Question = 6
        /* 
        int[] num1 ={99,65,43,56,32};
        int max = num1[0];
        for(int i= 1;i<num1.length;i++){
            if(num1[i]>max){
                max = num1[i];
            }
        }
        System.out.println(max);
        */

        //Question = 7
        /* 
        int[] num1 ={99,65,43,56,32};
        int mini = num1[0];
        for(int i= 1;i<num1.length;i++){
            if(num1[i]<mini){
                mini = num1[i];
            }
        }
        System.out.println(mini);
        */

        //Question = 8
        int[] num = {1,6,7,4,5,6,7};
        boolean IsSorted = true;
        boolean IsnotSorted = true;
        for(int i = 0;i<num.length-1;i++){
            if(num[i]>num[i+1]){
                IsSorted = false;
            }
            if(num[i]<num[i+1]){
                IsnotSorted = false;
            }
        }
        if(IsSorted || IsnotSorted){
            System.out.println("Is sorted");
        }else{
            System.out.println("is not sorted");
        }

        


        sc.close();
    }
}
