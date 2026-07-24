package collections;

import java.util.*;

public class FrequencyCount {
    static void frequencyCount(ArrayList<Integer> al){

        boolean[] visited = new boolean[al.size()];

        for(int i=0; i<al.size(); i++){

            if(visited[i]){
                continue;
            }

            int cnt = 1;

            for(int j = i+1; j<al.size(); j++){
                if(al.get(i).equals(al.get(j))){
                    cnt++;
                    visited[j] = true;
                }
            }

            System.out.println(al.get(i) + " -> " + cnt);
        }
    }
    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=0; i<n; i++){
        al.add(sc.nextInt());
        }

        frequencyCount(al);
    }
}
