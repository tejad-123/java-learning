public class TJ_27_arrays {
    static void main(String[] args) {
       /* float [] marks ={98f,45f,79.8f,99.9f,80f};
        String [] student ={"Tejas","Dron"};
        System.out.println(student[1]);*/


        int [] marks ={98,45,79,99,80};
        //System.out.println(marks.length);

        //Displaying the Array(Naive way);
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        //
        //Displaying the Array (for loop)
        System.out.println("Printing using for loop");
        for(int i = 0 ; i<marks.length; i++) {
            System.out.println(marks[i]);
        }

        //Displaying the Array in Reverse order (for loop)
        System.out.println("Printing using for loop in reverse order");
        for(int i = marks.length-1;i>=0; i--){
            System.out.println(marks[i]);
        }

        //Quick quiz = Displaying the Array (for-each loop)
        System.out.println("Printing using for-each loop");
        for(int element: marks){
            System.out.println(element);
        }
    }
}
