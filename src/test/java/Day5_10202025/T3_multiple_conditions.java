package Day5_10202025;

public class T3_multiple_conditions {
    public static void main(String[] args) {
        //declare three integer  variables
        int a = 30;
        int b = 20;
        int c = 10;

        //using multiple condition verify when a+b is greater than c, less than c or equal to c
        if ((a + b) > c) {
            System.out.println("A + B is greater than C");
        } else if ((a + b) < c) {
            System.out.println("A + B is less than C");
        } else {
            System.out.println("A + B is equal to C");
        }
    }//end of main
}//end of class
