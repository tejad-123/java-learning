import java.util.Scanner;

public class Datatype {
    public static void main(String[] args) {
        int Int;
        double Double;
        char Char;
        boolean bool;

        Scanner sc = new Scanner(System.in);
        System.out.print("Int : ");
        Int = sc.nextInt();
        System.out.print("Double : ");
        Double = sc.nextDouble();
        System.out.print("Char : ");
        Char = sc.next().charAt(0);
        System.out.print("boolean : ");
        bool = sc.nextBoolean();
        System.out.println(Int);
        System.out.println(Double);
        System.out.println(Char);
        System.out.println(bool);

        sc.close();
    }
}
