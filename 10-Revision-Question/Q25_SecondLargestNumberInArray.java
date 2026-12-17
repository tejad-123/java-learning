public class Q25_SecondLargestNumberInArray {
    public static void main(String[] args) {
        
        // Find the second-largest distinct element in an array without sorting it. Handle arrays that don't have a second distinct element.

        int[] arr = {21,34,23,54,67,54,78,31};
        int first =arr[0];
        int second = 0;
        for(int element : arr){
            if(first<element){
                second = first;
                first = element;
            }else if(element < first && element>second){
                second = element;
            }
        }
        System.out.println(first);
        System.out.println(second);
    }
}
