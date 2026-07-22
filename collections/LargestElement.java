package collections;

import java.util.ArrayList;

public class LargestElement {

    static void largestElement(ArrayList<Integer> al1){

        al1.add(10);
        al1.add(400);
        al1.add(50);
        al1.add(80);
        al1.add(30);
        al1.add(100);

        System.out.println(al1);

        //Find a Largest Element
        int max = al1.get(0);
        for(int i=1; i<al1.size(); i++){
            if(al1.get(i) > max){
                max = al1.get(i);
            }
        }
        System.out.println("Largest Element =" + max);
    }
    
    public static void main(String[] args) {
        
        ArrayList<Integer> al1 = new ArrayList<Integer>();      //Homogeneous
        //Find a Largest Element in a given ArrayList
        largestElement(al1);
    }
}
