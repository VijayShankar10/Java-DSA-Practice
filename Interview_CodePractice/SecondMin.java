import java.util.Scanner;

public class SecondMin {
    static int sminArray(int[] arr, int n){

        int minimum=Integer.MAX_VALUE;
        int sminimum=Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            if(arr[i]<minimum){
                sminimum = minimum;
                minimum = arr[i];
            }
            else if(arr[i]<sminimum && arr[i]!=minimum){
                sminimum = arr[i];
            }
        }
        return sminimum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        int res = sminArray(arr,n);
        System.out.println("Second Minimum in Array: "+ res);
    }
}
