public class sum_even {
    public static void main(String[] args) {
        int n = 10;
        int count = 1 ;
        int sum = 0 ;
        int evenNumber = 2 ;
        while(count <= n){
            sum += evenNumber ;
            evenNumber += 2 ;
            count++ ;
        }
        System.out.println("sum is : "+sum);
    }
}
