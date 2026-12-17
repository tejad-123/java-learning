import java.util.Scanner;

public class Question_21_30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // question = 1 ;
        //String name ;
        //System.out.print("Enter ");
        //name = sc.nextLine();
        //System.out.println("The Name is : "+name);

        // question = 2 ;
        String st = "Tejas";
        System.out.println(st.length());

        //question = 3 ;
        String up = "tejas jadon";
        System.out.println(up.toUpperCase());
        // Question = 4 ;
        String lc = "SHIVAM THAKUR";
        System.out.println(lc.toLowerCase());
        // question = 5 ;
        String TJ ="tejas jadon";
        String tj = "tejas jadon";
        System.out.println(TJ.equals(tj));
        // Question = 6 ;
        String h= "Hello";
        String w = "World";
        System.out.println(h.concat(w));
        // question = 7 ;
        System.out.println(h.contains("h"));
        // question = 8;
        System.out.println(h.charAt(0));

        // Question = 9 ; 
        String  hw = "Hello World tejas jadon";
        System.out.println(hw.replaceAll(" ",""));
        System.out.println(hw.trim());
        // question = 10;
        //StringBuilder sb = new StringBuilder();
        System.out.println(new StringBuilder(hw).reverse());


        sc.close();
    }
}
