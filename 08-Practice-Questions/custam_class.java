class square{
    public int side(int side){
        return side;
    }
    public void area(){
        
    }
}
// Question 2
class cellPhone{
    public void ringing(){
        System.out.println("ringing.....");
    }
    public void vibrating(){
        System.out.println("vibrating.....");
    }
    public void openweb(){
        System.out.println("Open chrome....");
    }
}
// Question 1
class Employee{
        int id;
        String name;
        public void printDetail(){
            System.out.println("My id is : "+id);
            System.out.println("My name is : "+name);
        }
    }

public class custam_class {
    public static void main(String[] args) {
        System.out.println("This is are custom class");
        // Question 1
        // Employee tejas = new Employee();
        // Employee dron = new Employee();

        // dron.id = 39;
        // dron.name="Dron";

        // tejas.id= 29;
        // tejas.name = "tejas";

        // tejas.printDetail();
        // dron.printDetail();

        // Question 2
        // cellPhone phone = new cellPhone();

        // phone.ringing();
        // phone.vibrating();
        // phone.openweb();
    }
}
