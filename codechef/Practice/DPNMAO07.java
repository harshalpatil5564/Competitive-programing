// Problem: DPNMAO07
// Platform: codechef
// Language: import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        int carry = 0, count = 0, sum = 0;

        while (x != 0 || y != 0) {
            int val1 = x % 10;
            int val2 = y % 10;

            sum = carry + val1 + val2;

            if (sum > 9) {
                carry = 1;
                count++;
            } else {
                carry = 0;
            }

            x /= 10;
            y /= 10;
        }
        System.out.println(count);
        sc.close();
    }
}
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/accenture-interview-questions/ACCNTRE05/problems/DPNMAO07?tab=solution
// Solved on: 2026-11-30T15:45:06.034Z

451 349