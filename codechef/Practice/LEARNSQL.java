// Problem: LEARNSQL
// Platform: codechef
// Language: import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here

	}
}
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/java/PJA02/problems/LEARNSQL?tab=Help
// Solved on: 2026-12-01T18:24:21.064Z

import java.util.Scanner;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);
        
        // Read R, C, and E
        int r = scanner.nextInt();
        int c = scanner.nextInt();
        int e = scanner.nextInt();
        
        // Calculate total cells: (initial rows + extra rows) * columns
        int totalCells = (r + e) * c;
        
        // Print the result
        System.out.println(totalCells);
        
        scanner.close();
    }
}