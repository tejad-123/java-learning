public class Q22_LargestAndSmallestNumber {
    public static void main(String[] args) {

        // Find the largest and smallest numbers in an array without using built-in methods.

        int[] arr = {23,56,32,78,43,78,89};
        int largest = 0;
        int small = arr[0];
        for(int element : arr){
            if(largest<element){
                largest = element;
            }else if(small>element){
                small = element; 
            }
        }
        System.out.println(largest);
        System.out.println(small);
    }
}
