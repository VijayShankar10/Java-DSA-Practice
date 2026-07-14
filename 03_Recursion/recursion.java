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
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        //print1(1,n);
        //print2(1,n);
        //print3(n,n);
        //print4(n,n);
        //print5(1,n);
        //print6(n, 0);
        //System.out.println(print7(n));
        System.out.println(print8(n));

        sc.close();
    }
}
