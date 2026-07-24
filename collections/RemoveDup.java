package collections;

import java.util.*;

public class RemoveDup {
    static void removeDup(ArrayList<Integer> al){
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0; i<al.size();i++){
            if(!result.contains(al.get(i))){
                result.add(al.get(i));
            }
        }
        System.out.println("Original Array List: "+al);
        System.out.println("After removing Duplicates: "+result);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> al = new ArrayList<>();
        for(int i=0; i<n; i++){
            al.add(sc.nextInt());
        }

        removeDup(al);
    }
}
