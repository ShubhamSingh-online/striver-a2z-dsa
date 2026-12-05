
/*
 * Problem: 341. Largest Odd Number in a String
 * Topic: Strings / Greedy
 * File: Largest_Odd_Number_in_String_341.java
 * Language: Java
 */

/*
 * Problem Statement:
 * Given a string s representing a large integer,
 * return the largest-valued odd number as a substring.
 *
 * The returned number must not contain leading zeros.
 * If no odd number exists, return an empty string.
 *
 * Approach:
 * 1. Start scanning the string from the right.
 * 2. Convert each character into its corresponding digit.
 * 3. Check whether the digit is odd.
 * 4. When the first odd digit is found, take the substring
 *    from index 0 to that position.
 * 5. Remove leading zeros from the resulting substring.
 * 6. If no odd digit is found, return an empty string.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public String largeOddNum(String s) {
        int right = s.length() - 1;

        while (right >= 0) {

            int digit = s.charAt(right) - '0';

            if (digit % 2 != 0) {
                String ans = s.substring(0, right + 1);
                return ans.replaceFirst("^0+", "");
            }

            right--;
        }

        return "";
    }
}

public class Largest_Odd_Number_in_String_341 {
    public static void main(String[] args) {
        String s = "0052468";

        Solution solution = new Solution();
        System.out.println(solution.largeOddNum(s));
    }
}
