class Employee{
    int id ;
    String name;
    public void printDetail(){
        System.out.println("My id is : "+id);
        System.out.println("My name is : "+name);
    }
}
public class TJ_38_custom_class {
    public static void main(String[] args) {
        System.out.println("This is our custom class");
        Employee tejas = new Employee(); //Instantiating a new Employee object
        Employee dron = new Employee(); //Instantiating a new Employee object

        // Setting Attributes
        tejas.id = 29;
        tejas.name = "Tejas";
        dron.id = 30;
        dron.name = "Dron";

        //Printing the Attributes
        tejas.printDetail();
        dron.printDetail();
//        System.out.println(tejas.id);
//        System.out.println(tejas.name);
    }
}
