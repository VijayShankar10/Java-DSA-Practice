import java.util.*;

public class numbers {

    public static int countDigits(int n) {
        int cnt = 0;
        while (n > 0) {
            cnt++;
            n /= 10;
        }
        return cnt;
    }

    public static int reverseDigits(int n) {
        int revNum = 0;
        while (n > 0) {
            int ld = n % 10;
            revNum = revNum * 10 + ld;
            n /= 10;
        }
        return revNum;
    }

    public static boolean palindrome(int n) {
        return n == reverseDigits(n);
    }

    public static boolean armstrongNum(int n) {
        int dup = n;
        int sum = 0;

        int digits = countDigits(n);

        while (n > 0) {
            int ld = n % 10;
            sum += (int) Math.pow(ld, digits);
            n /= 10;
        }

        return sum == dup;
    }

    public static void allDivisors(int n) {
        ArrayList<Integer> divisors = new ArrayList<>();

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                divisors.add(i);

                if (i != n / i) {
                    divisors.add(n / i);
                }
            }
        }

        Collections.sort(divisors);

        System.out.print("Divisors: ");
        for (int d : divisors) {
            System.out.print(d + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println("N: " + n);
        System.out.println("Digits: " + countDigits(n));
        System.out.println("Reverse: " + reverseDigits(n));

        if (palindrome(n)) {
            System.out.println(n + " is a Palindrome");
        } else {
            System.out.println(n + " is not a Palindrome");
        }

        if (armstrongNum(n)) {
            System.out.println(n + " is an Armstrong Number");
        } else {
            System.out.println(n + " is not an Armstrong Number");
        }

        allDivisors(n);

        sc.close();
    }
}