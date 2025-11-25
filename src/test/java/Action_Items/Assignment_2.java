package Action_Items;
import java.util.ArrayList;
public class Assignment_2 {
    public static void main(String[] args) {
        //using string (region) and integer (areaCode) creating both as an arrayList
        ArrayList <String> regions = new ArrayList<>();
        regions.add("New York");
        regions.add("Florida");
        regions.add("California");
        ArrayList <Integer> areaCode = new ArrayList<>();
        areaCode.add(212);
        areaCode.add(305);
        areaCode.add(213);
        //printing out the first and last value of regions list
        System.out.println("The first value of regions ArrayList is " + regions.get(0) + " " + "and the last value is " + regions.get(2));
        //printing out the second and third value of areaCode ArrayList
        System.out.println("Second value of areaCode ArryList is " + areaCode.get(1) + " " + "and the third value is " + areaCode.get(2));
        //printing out the size of the region list
        int size = regions.size();
        System.out.println("The size of the regions ArrayList: " + size);
    }//end of main
}//end of class
