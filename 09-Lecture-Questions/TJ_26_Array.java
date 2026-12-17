public class TJ_26_Array {
    static void main(String[] args) {
        /* Classroom of 500 student - You have to store marks of these 500 students
        You have 2 option :
        1. Creat 500 variables
        2. Use Arrays(recommended)
        */
        // There are three main ways to creat an arrays in java
        // 1. Declaration and memory allocation
        // int [] marks = new int[5];

        // 2 . Declaration and then memory allocation
//        int [] marks;
//        marks = new int[5];
        // Initialization
//        marks[0] = 100 ;
//        marks[1] = 60 ;
//        marks[2] = 70 ;
//        marks[3] = 90 ;
//        marks[4] = 86 ;
        // marks[5] = 96 ; throws an error

        // 3. Declaration, memory allocation and initialization together
        int [] marks ={ 98,65,78,65,43};
        System.out.println(marks[4]);

    }
}
