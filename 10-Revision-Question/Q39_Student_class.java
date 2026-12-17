import java.util.Scanner;

class student_detail{
    String name;
    int age;
    int marks;
    void PrintStudentDetail(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
    }
}
public class Q39_Student_class{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        student_detail sd = new student_detail();
        student_detail sd1 = new student_detail();

        sd.name = "tejas jadon";
        sd.age = 21;
        sd.marks = 86;

        sd1.name = "dron pratap singh";
        sd1.age = 18;
        sd1.marks = 95;

        sd.PrintStudentDetail();
        sd1.PrintStudentDetail();

        sc.close();
    }
}