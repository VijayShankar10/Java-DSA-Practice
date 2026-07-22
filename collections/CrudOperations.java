package collections;

import java.util.ArrayList;

public class CrudOperations {
    static void crudOperations(ArrayList<Object> al){

        // add elements
        al.add("Bike");
        al.add("Car");
        al.add("Bus");
        al.add("Lorry");
        al.add("Train");
        al.add("Flight");
        al.add("Cycle");

        System.out.println(al);

        //insert "Auto" at index 3
        al.set(3,"Auto");

        System.out.println(al);

        //remove "Auto" using index
        al.remove(3);

        System.out.println(al);

        //remove "Cycle" by passing value
        al.remove("Cycle");

        System.out.println(al);
    }
    public static void main(String[] args) {
        
        //Declare ArrayList
        ArrayList<Object> al = new ArrayList<Object>();     //Hetrogeneous 
        //Do a Basic Crud Operations
        crudOperations(al);
    }
}
