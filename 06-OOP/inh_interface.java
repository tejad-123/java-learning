public class inh_interface {
    public static void main(String[] args) {
        sampleclass obj = new sampleclass();
        obj.student_1();
        obj.student_2();
        obj.student_3();
        obj.student_4();
    }
}
interface class_1{
    void student_1();
    void student_2();
}
interface class_2 extends class_1{
    void student_3();
    void student_4();
}
class sampleclass implements class_2{
    public void student_1(){
        System.out.println("student 1");
    }
    public void student_2(){
        System.out.println("student 2");
    }
    public void student_3(){
        System.out.println("student 3");
    }
    public void student_4(){
        System.out.println("student 4");
    }
    
}
