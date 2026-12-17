public class TJ_32_method_overloading {
    static void foo(){
        System.out.println("Good Morning bro!");
    }
    static void foo(int a){
        System.out.println("Good Morning bro!"+a);
    }
    static void foo(int a ,int b){
        System.out.println("Good Morning bro!"+a);
        System.out.println("Good Morning bro!"+b);
    }
    static void foo(int a ,int b,int c){
        System.out.println("Good Morning bro!"+a);
        System.out.println("Good Morning bro!"+b);
    }
    static void change(int a){
         a = 98;
    }
    static void change2(int[] arr){
        arr[0] = 98;
    }
    static void tellJoke(){
        System.out.println("I invented a new word!\n"+
                "Plagiarism!");
    }
    static void main(String[] args) {
//        tellJoke();
        //case 1 : Changing the Integer
//        int x = 45;
//        change(x);
//        System.out.println("The value of x after running change is : "+marks);

        //case 2 : Changing the Arrays
//        int [] marks = {53,73,77,89,98,94};
//        change2(marks);
//        System.out.println("The value of marks after running change is : "+marks[0]);

        //Method overloading
        foo();
        foo(4000);
        foo(4000,3000);
        //Arguments are actual!
    }
}
