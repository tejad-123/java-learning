public class TJ_15_ps3 {
    static void main(String[] args) {
//
//        Question = 1

        String name = "TEJAS";
        name = name.toLowerCase();
        System.out.println(name);

        // Question = 2

        String text = "To Lower Case ";
        text = text.replace(" ","_");
        System.out.println(text);

        // Question = 3

        String letter = "Dear <|name|>, Thanks a lot !";
        letter = letter.replace("<|name|>","Tejas");
        System.out.println(letter);

        // Question = 4

        String space = "Tejas Jadon is My  name ";
        System.out.println(space.indexOf("  "));
        System.out.println(space.indexOf("   "));

        // Question = 5

        String letter2 = "Dear Harry ,\n\t This Java course is nice\n\t thanks! ";
        System.out.println(letter2);









    }
}
