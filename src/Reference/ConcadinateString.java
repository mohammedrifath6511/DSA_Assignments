package Reference;

import java.util.Scanner;

public class ConcadinateString {
	public static void main(String[] args) {
		// Create Scanner object for input
        Scanner sc = new Scanner(System.in);
        // Input first string
        String str1 = sc.next();

        // Input second string
        String str2 = sc.next();

        // Create Solution object
        Solution obj = new Solution();

        // Compare strings and print result
        if (obj.compareStrings(str1, str2))
            System.out.println("Strings are equal");
        else
            System.out.println("Strings are not equal");

        sc.close();
    }
}
class Solution {
	public boolean compareStrings(String str1, String str2) {
        // Return true if strings are equal
        return str1.equals(str2);
    }
}

