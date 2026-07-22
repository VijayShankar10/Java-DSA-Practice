import java.util.*;

class recursion {

    static void print1(int i, int n){   //Print "name" N times
        if(i>n) return;
        System.out.println("Vijay");
        print1(i+1,n);
    }

    static void print2(int i, int n){   //Print from 1 to n
        if(i>n) return;
        System.out.println(i);
        print2(i+1,n);
    }

    static void print3(int i, int n){   //Print from n to 1
        if(i<1) return;
        System.out.println(i);
        print3(i-1,n);
    }

    static void print4(int i, int n){   //Print from 1 to n(backtrack)
        if(i<1) return;
        print4(i-1,n);
        System.out.println(i);
    }

    static void print5(int i, int n){   //Print from n to 1(backtrack)
        if(i>n) return;
        print5(i+1, n);
        System.out.println(i);
    }

    static void print6(int n, int sum){     //Parameterised Recursion
        if(n<1){
            System.out.println(sum);
            return;
        }
        print6(n-1, sum+n);
    }

    static int print7(int n){   //Functional Recursion
        if(n==0) return 0;
        return n + print7(n-1);

    }

    static int print8(int n){   //Factorial of "n" in recursion
        if(n==0) return 1;
        return n*print8(n-1);
    }

    public void print9(int [] arr){   //Recursion using two pointers
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }
    }

    void print10(int [] arr){   //Recursion using single pointer
        for(int i=0; i<arr.length/2; i++){
            int temp = arr[i];
            arr[i] = arr[arr.length-i-1];
            arr[arr.length-i-1] = temp;
        }
    }

    static boolean print11(int i, String s){    //Recursion for palindrome
        if(i>=s.length()/2) return true;
        if(s.charAt(i)!=s.charAt(s.length()-i-1)) return false;
        return print11(i+1, s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //int n = sc.nextInt();
        String s = sc.nextLine();

        //print1(1,n);
        //print2(1,n);
        //print3(n,n);
        //print4(n,n);
        //print5(1,n);
        //print6(n, 0);
        //System.out.println(print7(n));
        //System.out.println(print8(n));
        /*int[] arr = new int[n];
        for(int i=0; i<n; i++) arr[i]=sc.nextInt();

        recursion rec = new recursion();
        //rec.print9(arr);
        rec.print10(arr);

        for(int num:arr){
            System.out.print(num+" ");
        }*/

        if (print11(0, s))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        sc.close();
    }
}
