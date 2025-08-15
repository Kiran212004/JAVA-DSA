
import java.util.ArrayList;
import java.util.Scanner;

public class arrays{
    // syntax
    // datatype[] var_name=new datatype[size]; initialization of array
    // datatype[] var={value1,value 2........}
    // declaration of array datatype[] var;

    //Arrays.toString(arr)  prints the entire array string
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList(3);
        // list.add(10);
        // list.add(20);
        // list.add(30);
        // list.add(40);
        // list.add(50);
        // System.out.println(list);
        // System.out.println(list.contains(40));
        // remove(2),set(0,99) 0 is the location and 99 is the changed value are operations in ArrayList

        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++){
            list.add(sc.nextInt());
        }
        for(int i=0;i<5;i++){
            System.out.println(list.get(i));
            // get is used to fetch the elements in the list
        }
    }
}