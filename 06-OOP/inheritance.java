public class inheritance {
    public static void main(String[] args) {
        Drived d = new Drived();
        System.out.println(d.y);
        System.out.println(d.myname);
        }
    }
class Bass{
    int x = 57 ;
    String myname ="tejas jadon";
}
class Drived extends Bass {
    int y = 45;
    String name = "Dron pratap";
}
