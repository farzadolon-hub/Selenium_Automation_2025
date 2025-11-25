package Day2_10072025;

import java.util.ArrayList;

public class T3_ArrayList_String {
    public static void main(String[] args) {
        //create countries array list
        ArrayList <String> countries =new ArrayList<>();
        countries.add("USA");
        countries.add("China");
        countries.add("BAngladesh");
        countries.add("Canada");
        //print out first and last value
        System.out.println("First value is " + countries.get(0) + " and the last value is " + countries.get(2));

        countries.add("maxico");
        System.out.println("The new value is " + countries.get(4));
    }
}//end of class
