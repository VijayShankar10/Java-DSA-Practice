package collections;

import java.util.*;

public class ReverseArray {
    static void reverseArray(ArrayList<Integer> al){
        int left = 0;
        int right = al.size()-1;

        while(left<right){
            int temp = al.get(left);
            al.set(left,al.get(right));
            al.set(right, temp);

            left++;
            right--;
        }
        System.out.println("Reversed Array: "+al);
    }

    public static void main(String[] args) {
        //Reverse an array
        ArrayList<Integer> al = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            al.add(sc.nextInt());
        }
        System.out.println("Original Array: "+al);
        reverseArray(al);
    }
}
