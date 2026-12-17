public class constructors {
    public static void main(String[] args) {
        Studentdetail student = new Studentdetail();
        System.out.println(student.name);
        System.out.println(student.roll_number);
        System.out.println(student.course);
        System.out.println(student.father_name);
    }
}
class Studentdetail{
    int roll_number;
    String name;
    String course;
    String father_name;
    public Studentdetail(){
        name = "Tejas jadon " ;
        roll_number = 54 ;
        course = "B.C.A";
        father_name = "Bablu singh";
    }
}
