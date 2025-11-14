package h2;

public class H2_main {
    public static void main(String[] args) {
        boolean x = true;
        boolean y = true;
        boolean a = true;
        boolean b = true;
        boolean c = true;
        int input = 10;
        if (input == 10 || input == 11) {
            x = true;
        }
        else {
            x = false;
             }
        if (input == 11 || input == 1) {
            y = true;
        }
        else {
            y = false;

        }
        if  ( x == true && y == true) {
            a = true;
        }
        else {
            a = false; }
        if ( x == true || y != x ) {
            b = true;
        }
        if ( a == true ) {
            c = false;
        }
        if ( x == true && y == false) {
            c = true;
        }


        if ( x == false && y == true ) {
            c = false;
        }

        if ( x == false && y == false) {
            c = true;
        }
        System.out.println("x: " + x + ", y: " + y + ", a: " + a + ", b: " + b + ", c: " + c);







    }

}
