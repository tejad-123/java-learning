public class Q27_RemoveDuplicatNumberInArray {
    public static void main(String[] args) {
        // Very importent 
        // Given an array, print its distinct elements only, without using collections such as HashSet.

        int[] arr = {21,34,23,54,67,21,54,34,78,31,66};

        for(int i=0;arr.length>i;i++){
        boolean found = false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    found = true;
                    break;
                }
            }
            if(found == false){
                System.out.println(arr[i]);
            }
        }
    }
}