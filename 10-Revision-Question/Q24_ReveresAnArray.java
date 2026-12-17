public class Q24_ReveresAnArray {
    public static void main(String[] args) {
        
        // Reverse an array without using another array. Print the reversed array.

        int[] arr = {34,56,7,83,25,43,45,65};
        for(int i = arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}
