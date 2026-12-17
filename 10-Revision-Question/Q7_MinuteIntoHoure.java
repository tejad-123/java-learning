import java.util.Scanner;
public class Q7_MinuteIntoHoure {
    public static void main(String[] args) {
        // Convert a given number of minutes into hours and remaining minutes.
        Scanner sc = new Scanner(System.in);

        int min = sc.nextInt();
        int houre = min/60;
        int m = min%60;
        System.out.println(houre+" houre : "+m+" min");
        
        sc.close();
    }
}
