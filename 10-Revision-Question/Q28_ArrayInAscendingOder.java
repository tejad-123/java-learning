public class Q28_ArrayInAscendingOder {
    public static void main(String[] args) {
        
        // Sort an integer array in ascending order without using Arrays.sort().

        int[] arr = {34,12,56,9,23,74,2,632,12,65,212,78};

        for(int i=0 ;i<arr.length;i++){
            for(int j =i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
                System.out.println(arr[i]);
        }
        
    }
}
