public class TJ_33_varargs {
//    static int sum(int a,int b){
//        return a+b;
//    }
//    static int sum(int a,int b,int c){
//        return a+b+c;
//    }
//    static int sum(int a,int b,int c,int d){
//        return a+b+c+d;
//    }
    static int sum(int x,int ...arr){
        //Available as int [] arr
        int sum = x;
        for(int element : arr){
            sum+=element;
        }
        return sum;
    }
    static void main(String[] args) {
        System.out.println("Welcome to Varargs Tutorial");
        System.out.println("The Sum of 4 and 5 is : "+sum(4,5));
        System.out.println("The Sum of 7 and 5 is : "+sum(7,5));
        System.out.println("The Sum of 4,3 and 5 is : "+sum(4,3,5));
        System.out.println("The Sum of 4,3 and 5 is : "+sum(4,3,5,6));

    }
}
