package Day3_10132025;

import java.util.ArrayList;

public class T1_For_loop {
    public static void main(String[] args) {
        //create a array list of cities
        ArrayList <String>cities = new ArrayList<>();
        cities.add("Brooklyn");
        cities.add("Queens");
        cities.add("Manhattan");
        cities.add("Bronx");
        cities.add("Stalen Island");

        //Iterate through the entire list of cities and print out each one
        for (int i=0; i<cities.size(); i++){
            System.out.println("City is " + cities.get(i));
        }
    }
}
