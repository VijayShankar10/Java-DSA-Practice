package collections;

import java.util.*;

public class RotateArray {
    static void rotateArray(ArrayList<Integer> al, int k, int n){

        ArrayList<Integer> result = new ArrayList<>();

        k = k%n;

        for(int i=n-k; i<n; i++){
            result.add(al.get(i));
        }
        for(int i=0; i<=k; i++){
            result.add(al.get(i));
        }
        System.out.println("Original Array: "+al);
        System.out.println("Rotated Array: "+result);
    }
    public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);
     int n = sc.nextInt();

     ArrayList<Integer> al = new ArrayList<>();

     for(int i=0; i<n; i++){
        al.add(sc.nextInt());
     }
     
     int k = sc.nextInt();

     rotateArray(al,k,n);
    }
}
