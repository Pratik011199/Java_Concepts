package QUESTIONS;

import java.util.Scanner;

public class Prime_Number {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = s.nextInt();
        boolean ans = checkPrimeNumber(n);
        System.out.println(ans);

    }

    public static boolean checkPrimeNumber(int n) {
        if (n <= 1) {
            return false;
        }
        int c = 2;
        while (c * c <= n) {
            if (n % c == 0) {
                return false;
            }
            c++;
        }
        return c * c > n;
    }
}

