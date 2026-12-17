public class Pulle {
    public static void main(String[] args) {
        int x = 0;
        while(x<3){
            System.out.print("a");
            if(x<1){
                System.out.print(" ");
            }
            if(x>1){
            System.out.print("noise");
            }
            System.out.println("");
            x = x +1 ;
        }
    }
}
