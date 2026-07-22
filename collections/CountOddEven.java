package collections;

import java.util.ArrayList;
import java.util.Scanner;

public class CountOddEven {
    static void countOddEven(ArrayList<Integer> al2){
        int even = 0;
        int odd = 0;
        for(int i=0; i<al2.size(); i++){
            if(al2.get(i)%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Even Number Count: "+ even);
        System.out.println("Odd Number Count: "+ odd);
        
    }
    public static void main(String[] args) {
        //Find the count of even and odd number in a given ArrayList
        ArrayList<Integer> al2 = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            al2.add(sc.nextInt());
        }
        countOddEven(al2);
    }
}
