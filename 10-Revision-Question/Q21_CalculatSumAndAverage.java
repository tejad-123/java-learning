public class Q21_CalculatSumAndAverage {
    public static void main(String[] args) {
        
        //Given an integer array, calculate the sum and average of all its elements using a loop.
        
        double[] arr ={23,45,67,87,64,24};
        double sum = 0;

        for(double element : arr){
            sum = element + sum;
        }
        System.out.println(sum);
        double avg = sum/arr.length;
        System.out.println(avg);
    }
}
