public class TJ_28_Array {
    static void main(String[] args) {
        // int [] marks ; // A 1-D Array
        int [][] Flats ; // A 2-D Array
        Flats = new int [2][3];
        Flats[0][0] = 101;
        Flats[0][1] = 102;
        Flats[0][2] = 103;
        Flats[1][0] = 201;
        Flats[1][1] = 202;
        Flats[1][2] = 203;

        //Displaying the 2-D Array (for loop)
        System.out.println("Printing a 2-D Array using for loop");
        for(int i=0;i<Flats.length;i++){
            for(int j=0;j<Flats[i].length;j++){
                System.out.print(Flats[i][j]);
                System.out.print(" ");
            }
            System.out.println("");
        }
    }
}
