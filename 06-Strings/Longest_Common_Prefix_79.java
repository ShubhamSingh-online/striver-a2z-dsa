
/*
 * Problem: 79. Longest Common Prefix
 * Topic: Strings
 * File: Longest_Common_Prefix_79.java
 * Language: Java
 */

/*
 * Problem Statement:
 * Given an array of strings, find the longest common
 * prefix among all strings.
 *
 * If no common prefix exists, return an empty string.
 *
 * Approach:
 * 1. Assume the first string is the common prefix.
 * 2. Iterate through the remaining strings.
 * 3. Check whether each string starts with the current prefix.
 * 4. If it doesn't, remove the last character from the prefix.
 * 5. Repeat until a match is found or the prefix becomes empty.
 * 6. Return the final common prefix.
 *
 * Time Complexity: O(n * m)
 * Space Complexity: O(m)
 *
 * n = Number of strings
 * m = Length of the first string
 */

class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);

                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }
}

public class Longest_Common_Prefix_79 {
    public static void main(String[] args) {
        String[] strs = {"flower", "flow", "flight"};

        Solution solution = new Solution();
        System.out.println(solution.longestCommonPrefix(strs));
    }
}
