public class TJ_31_methods {

     static int logic(int x, int y){
        // without creating a object
        int z;
        if(x>y){
            z = x+y;
        }
        else{
            z = (x+y)*5;
        }
        return z;//this is come to 'c'
    }

    static void main(String[] args) {
//        TJ_31_methods obj = new TJ_31_methods();
        int a = 5;
        int b = 7;
        int c;
        c = logic(a,b);
//        c = obj.logic(a,b);//This going to copy in method

        int a1 = 1;
        int b1 = 2;
        int c1;
        c1 = logic(a1,b1);
        System.out.println(c);
        System.out.println(c1);

    }
}
