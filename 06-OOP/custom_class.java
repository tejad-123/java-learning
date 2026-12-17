public class custom_class {
    public static void main(String[]args){
        System.out.println("This is my custom class");
        Student tejas = new Student();
        tejas.roll_number = 54;
        tejas.name = "Tejas jadon" ;
        tejas.course = "B.C.A";
        tejas.father_name = "Bablu singh" ;
        System.out.println("student roll number : "+tejas.roll_number);
        System.out.println("student name : "+tejas.name);
        System.out.println("student course : "+tejas.course);
        System.out.println("student father name : "+tejas.father_name);
    }
}
class Student{
    int roll_number;
    String name;
    String course;
    String father_name;
}