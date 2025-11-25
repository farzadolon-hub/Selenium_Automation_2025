package Day2_10072025;

import java.util.ArrayList;

public class T4_ArrayList_Int {
    public static void main(String[] args) {
        //declARE THE iNTEGER areaCode ArrayList
        ArrayList <Integer> areaCode = new ArrayList<>();
        areaCode.add(212);
        areaCode.add(516);
        areaCode.add(716);
        areaCode.add(917);

        //print out the first and the last area code from the Integer arrayList
        System.out.println("First value is " + areaCode.get(0) + " and the last value is " + areaCode.get(3));
    }//end of main
}//end os class
