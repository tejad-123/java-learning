import java.util.Scanner;

// Create three overloaded methods named area() to calculate:
// The area of a square.
// The area of a rectangle.
// The area of a circle.
// Call each method from main().

class Q34_MethodAreaCalculate{
    static int AreaOfSquare(int side){
        return side * side;
    }
    static int AreaOfrectangle(int l ,int b){
        return l*b;
    }
    static double AreaOfCircle(double r){
        return 3.14*r*r;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the charcter: ");
        System.out.println("S for Area of Squre ");
        System.out.println("R for Area of rectangle ");
        System.out.println("C for Area of Circle ");
        char ch = sc.next().charAt(0);

        switch(ch){
            case 'S':
                System.out.print("Enter the side : ");
                int s = sc.nextInt();
                System.out.println("Area is : "+AreaOfSquare(s));
                break ;
            case 'R':
                System.out.println("Enter the length and breath : ");
                int l = sc.nextInt();
                int b = sc.nextInt();
                System.out.println("Area is : "+AreaOfrectangle(l, b));
                break;
            case 'C':
                System.out.println("Enter the radius : ");
                int r = sc.nextInt();
                System.out.println("Area is : "+AreaOfCircle(r));
                break;
            default :
            System.out.println("Invalid charcter");
            break;
        }
        sc.close();
    }
}