public class Question_33 {
    public static void main(String[] args) {
        //Question = Write a program to find the largest among three numbers.
        int a = 2 ;
        int b = 4;
        int c = 6 ;
        if(a>b&&a>c){
            System.out.println("The greatest number in three is : "+a);
        }else if(b>a&&b>c){
            System.out.println("The greatest number in three is : "+b);
        }else if(c>a&&c>b){
            System.out.println("The greatest number in three is : "+c);
        }else{
            System.out.println("Three number are equal ");
        }
    }
}
