import java.util.Scanner;
class Circle{
    double radius;
    public void setRadius(int radius){
        this.radius = radius;
    }
    public void Areacircle(){
        System.out.println("Area is : "+(3.14*radius*radius));
    }
    public void circumfrance(){
        System.out.println("circumfrance is : "+(2*3.14*radius));
    }
}
class TommyGame{
    public void hit(){
        System.out.println("Hitting......");
    }
    public void run(){
        System.out.println("Running.....");
    }
    public void Firing(){
        System.out.println("Firing......");
    }
}
class Rectangle{
    int length;
    int breath;
    public void setLengthOrBreath(int length,int breath){
        this.length=length;
        this.breath=breath;
    }
    public void AreaRectangle(){
        System.out.println("Area of Rectangle : "+(length*breath));
    }
    public void PerimeterOfRectangle(){
        System.out.println("Pemireter of Rectangle : "+2*(length+breath));
    }
}
class Square{
    int side;
    public void setSide(int side){
        this.side = side;
    }
    public void AreaOfSqure(){
        System.out.println("Area is Squre : "+(side*side));
    }
    public void PerimeterOfSqure(){
        System.out.println("Perimeter is of SQure : "+(4*side));
    } 
}
class cellPhone{
    String ringing;
    String vibrating;
    String call;
    public void Ring(){
        System.out.println("Ringing.......");
    }
    public void vibrating(){
        System.out.println("Vibrating......");
    }
    public void Call(String call){
        System.out.println("calling "+call+" ......");
    }
}

class employee{
    int salary;
    String name;
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setSalary(int salary){
        this.salary = salary;
    }
    public int getSalary(){
        return salary;
    }
    public void printDetail(){
        System.out.println(getName());
        System.out.println(getSalary());
    }
}

public class TJ_39_ch_8_ps{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Question 6

        // Circle c = new Circle();

        // c.setRadius(4);

        // c.Areacircle();        
        // c.circumfrance();        

        // Question 5

        // TommyGame tg = new TommyGame();

        // tg.hit();
        // tg.run();
        // tg.Firing();

        // Queston 4

        Rectangle ra = new Rectangle();

        ra.setLengthOrBreath(8, 3);

        // ra.AreaRectangle();
        // ra.PerimeterOfRectangle();

        // Question 3

        Square sq = new Square();

        sq.setSide(6);

        // sq.AreaOfSqure();
        // sq.PerimeterOfSqure();

        // Question 2

        // cellPhone cp = new cellPhone();

        // cp.Call("shival");
        // cp.Ring();

        // Question 1

        employee em = new employee();
        employee e1 = new employee();

        em.setName("Tejas jadon");
        e1.setName("Himanshu");

        em.setSalary(50000);
        e1.setSalary(40000);

        // em.printDetail();
        // e1.printDetail();

        sc.close();
}
}