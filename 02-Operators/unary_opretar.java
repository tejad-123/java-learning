public class unary_opretar {

    // unary opretar plus and minus
    static void opretar(int a){
        a++;
    System.out.println("a : "+a);
    System.out.println("a : "+  -a);
}
//increment and decrement
    static void opretar(int a, int b){
    System.out.println("before the increment : "+a);
    a++;
    System.out.println("after the increment : "+a);
    System.out.println("before the decrement : "+b);
    b--;
    System.out.println("after the decrement : "+b);
}
    public static void main(String[] args) {
        opretar(5);
        opretar(17,55);

    }
}

