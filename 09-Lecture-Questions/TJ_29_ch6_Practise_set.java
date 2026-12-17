import java.util.Scanner;
public class TJ_29_ch6_Practise_set {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Question = 1 Creat A Array of 5 floating values and there Calculate sum
        // part = 1
//        float[] sum ={99.5f,45.5f,20.5f,45.5f,40.5f};
//        System.out.print("Sum is : ");
//        System.out.println(sum[0]+sum[1]+sum[2]+sum[3]+sum[4]);

        //part = 2
//        float[] marks ={99.5f,45.5f,20.5f,45.5f,40.5f};
//        float sum1 = 0;
//        for(float sum2: marks){
//            sum1 = sum1+sum2;
//        }
//        System.out.println("The value is  : "+sum1);

        //questin = 2
        //part = 1
//       int[] num ={2,4,6,8,9,3};
//        int n;
//        int i;
//        System.out.print("Enter the number : ");
//        n = sc.nextInt();
//        for( i=0;i<num.length;i++) {
//            if (num[i] == n) {
//                System.out.println("it present");
//            }
//          }
//        if(i==num.length){
//            System.out.println("It is not present")
//        }
//       }


        //part = 2
//        int[] num1 ={2,4,6,8,9,3};
//        int N;
//        boolean IsInArray = false ;
//        System.out.print("Enter the number : ");
//        N = sc.nextInt();
//        for(int element: num1) {
//            if(element == N){
//                IsInArray = true ;
//                break;
//            }
//        }
//        if(IsInArray){
//            System.out.println("The number is present in array");
//        }else {
//            System.out.println("The number is not present in array");
//        }


        // question = 3
        /*
        float[] marks = {56,86,96,40,65,75};
        float  mark = 0;
        for(float element : marks){
            mark = mark + element;
        }
        float avg = mark/marks.length;
        System.out.println("The Average Mark is : "+avg);
         */


        // Question = 4
        //part = 1 ;
    /*
        int[][] House ;
        House = new int[2][3];
        House[0][0]=204;
        House[0][1]=205;
        House[0][2]=206;
        House[1][0]=401;
        House[1][1]=402;
        House[1][2]=403;

        for(int i = 0;i<House.length;i++){
            for(int j = 0 ; j<House[i].length;j++){
                System.out.print(House[i][j]);
                System.out.print(" ");
            }
            System.out.println("");
        }
      */

        // part = 2 ;
        /*

        int[][] mat1 ={{1,2,3},
                        {4,5,6}};
        int[][] mat2 ={{11,12,13},
                        {14,15,16}};
        int[][] result = {{0,0,0},
                        {0,0,0}};
        for(int i = 0 ; i < mat1.length ; i++){
            for(int j = 0 ; j < mat1[i].length ; j++){
                result[i][j] = mat1[i][j] + mat2[i][j];
                System.out.print(" "+result[i][j]);
            }
            System.out.println("");
        }

         */

/*
        //question = 5
        int[] n = {9,8,6,5,4,3,2,1};
        for(int i =n.length-1;i>=0;i--){
            System.out.println(n[i]);
        }
 */
        /*
        //question = 6 Find Biggest number in the Arrays
        int[] big ={4,5,6,7,8,9};
        for (int i=0;i<big.length;i++){
            if(big[i]>=big[0] && big[i]>=big[1] && big[i]>=big[2] && big[i]>=big[3] && big[i]>=big[4] && big[i]>=big[5]) {
                System.out.println("The biggest number is : " + big[i]);
            }
        }
        */
/*
        //question = 7 Find smallest number in the Arrays
        int[] big ={4,5,6,7,8,9};
        for (int i=0;i<big.length;i++){
            if(big[i]<=big[0] && big[i]<=big[1] && big[i]<=big[2] && big[i]<=big[3] && big[i]<=big[4] && big[i]<=big[5]) {
                System.out.println("The smallest number is : " + big[i]);
            }
        }
 */
/*
        // Scanner based question
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int f = sc.nextInt();
        int[] big ={a,b,c,d,e,f};
        for (int i=0;i<big.length;i++) {
            if (big[i] <= big[0] && big[i] <= big[1] && big[i] <= big[2] && big[i] <= big[3] && big[i] <= big[4] && big[i] <= big[5]) {
                System.out.println("The smallest number is : " + big[i]);
            }
        }
 */
/*
        int[] big ={4,5,6,7,8,9};
            if(big[0]>big[1]&& big[1]>big[2]&& big[2]>big[3]&& big[3]>big[4] && big[4]>big[5]) {
                System.out.println("sorted");
            }
            else if(big[0]<big[1]&& big[1]<big[2]&& big[2]<big[3]&& big[3]<big[4] && big[4]<big[5]) {
            System.out.println("sorted");
        }
            else{
                System.out.println("not sorted");
            }

 */
        //part = 2 ;
        /*
        int[] big ={4,5,8,7,8,9};
        boolean isSorted = true;
        for (int i=0;i<big.length-1;i++) {
            if (big[i] > big[i + 1]) {
                isSorted = false;
                break;
            }
        }
            if(isSorted){
                System.out.println("The Arrays are sorted");
            }else{
                System.out.println("The Arrays are not sorted");
            }
         */
        sc.close();
    }
}
