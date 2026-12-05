
/*
 * Problem: 895. Palindrome Check
 * Topic: Strings / Two Pointers
 * File: Palindrome_Check_895.java
 * Language: Java
 */

/*
 * Problem Statement:
 * Given a string s, return true if it is a palindrome,
 * otherwise return false.
 *
 * Approach:
 * 1. Initialize two pointers:
 *    - left at the beginning of the string.
 *    - right at the end of the string.
 * 2. Compare the characters at both positions.
 * 3. If they are different, return false.
 * 4. Otherwise, move left forward and right backward.
 * 5. If all characters match, return true.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public boolean palindromeCheck(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}

public class Palindrome_Check_895 {
    public static void main(String[] args) {
        String s = "madam";

        Solution solution = new Solution();
        System.out.println(solution.palindromeCheck(s));
    }
}
