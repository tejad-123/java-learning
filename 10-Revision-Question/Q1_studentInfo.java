// I not use any intput estatment int question 
public class Q1_studentInfo {
    public static void main(String[] args) {
        // Create variables for a student's name, age, height and pass/fail status. Print all the information.
        System.out.println("Enter the name ,age,heigth");
        String name = "tejas jadon";
        int age = 21;
        float heigth = 5.5f;
        System.out.println(name);
        System.out.println(age);
        System.out.println(heigth);
        System.out.println("Enter the marks of all Subject");
        int m = 88;
        int h = 99;
        int ph = 56;
        int ch = 68;
        int e = 76;
        int avg = (m+h+ph+ch+e)/5;
        if(avg>=40){
            System.out.println("pass");
        }else{
            System.out.println("fail");
        }

    }
}
