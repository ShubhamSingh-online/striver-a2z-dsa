
/*
 * Problem: 357. Reverse a String II
 * Topic: Strings / Two Pointers
 * File: Reverse_a_String_II_357.java
 * Language: Java
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Problem Statement:
 * Reverse the given list of characters in place.
 * Do not return anything and use O(1) extra memory.
 *
 * Approach:
 * 1. Initialize two pointers:
 *    - left at the beginning of the list.
 *    - right at the end of the list.
 * 2. Swap the characters at both positions.
 * 3. Move left forward and right backward.
 * 4. Continue until both pointers meet or cross.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public void reverseString(List<Character> s) {
        int left = 0;
        int right = s.size() - 1;

        while (left < right) {
            char temp = s.get(left);
            s.set(left, s.get(right));
            s.set(right, temp);

            left++;
            right--;
        }
    }
}

public class Reverse_a_String_II_357 {
    public static void main(String[] args) {
        List<Character> s = new ArrayList<>(
            Arrays.asList('h', 'e', 'l', 'l', 'o')
        );

        Solution solution = new Solution();
        solution.reverseString(s);

        System.out.println(s);
    }
}
