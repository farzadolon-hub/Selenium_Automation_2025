package Day3_10132025;

public class T2_while_loop {
    public static void main(String[] args) {
        //create a liner Array pf countries
        String[] countries = new String[]{"USA","Canada","Mexico","Bangladesh","China","India"};

        //loop through entire linear array and print out of the value using while
        int i = 0;//starting point comes first

        while (i < countries.length){
            System.out.println("Countries is " + countries[i]);

            i++; //which is same as i = i+1
        }
    }
}
