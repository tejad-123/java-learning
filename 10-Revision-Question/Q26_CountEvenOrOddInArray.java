public class Q26_CountEvenOrOddInArray {
    public static void main(String[] args) {
        
        // Count the number of even and odd elements in an integer array.

        int[] arr = {21,34,23,54,67,54,78,31,66};
        int even = 0;
        int odd = 0;

        for(int number : arr){
            if(number%2==0){
                even = even + 1;
            }else{
                odd = odd +1;
            }
        }
        System.out.println(even);
        System.out.println(odd);

    }
}
