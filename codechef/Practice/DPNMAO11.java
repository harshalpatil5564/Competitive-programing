// Problem: DPNMAO11
// Platform: codechef
// Language: import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        for (int i = 1; i <= n; i++) {
            int sum = 0;
            int temp = i;
            while (temp > 0) {
                if (temp % 2 == 0) {
                    sum += 1;
                } else {
                    sum += 2;
                }
                temp /= 2;
            }
            if (sum % 2 != 0) {
                count++;
            }
        }
        System.out.println(count);
    }
}
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/accenture-interview-questions/ACCNTRE05/problems/DPNMAO11?tab=solution
// Solved on: 2026-11-30T15:44:44.141Z

5