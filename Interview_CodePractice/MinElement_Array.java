import java.util.Scanner;

public class MinElement_Array {
    static int minArray(int[] arr, int n){
        int minimum=arr[0];
        for(int i=0; i<n; i++){
            if(arr[i]<minimum){
                minimum = arr[i];
            }
        }
        return minimum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        int res = minArray(arr,n);
        System.out.println("Minimum in Array: "+ res);
    }
}
