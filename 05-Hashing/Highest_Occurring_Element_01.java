
// Problem: Highest Occurring Element in an Array
// Topic: Hashing
// File: Highest_Occurring_Element_01.java
// Language: Java

import java.util.HashMap;
import java.util.Map;

/*
Problem Statement:
Given an array nums of n integers, find the
element that occurs the maximum number of times.

If multiple elements have the same maximum
frequency, return the smallest among them.

Approach:
- Create a HashMap to store elements and frequencies
- Traverse the array and update each element's frequency
- Initialize maxCount as 0
- Initialize answer as Integer.MAX_VALUE
- Traverse the HashMap entries
- If an element has a higher frequency:
    - Update maxCount and answer
- If frequencies are equal:
    - Choose the smaller element
- Return the final answer

Time Complexity: O(n) average
Space Complexity: O(n)
*/

class Solution {

    public int mostFrequentElement(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each element
        for (int num : nums) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxCount = 0;
        int answer = Integer.MAX_VALUE;

        // Find the highest frequency element
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int key = entry.getKey();
            int value = entry.getValue();

            if (value > maxCount) {

                maxCount = value;
                answer = key;

            } else if (value == maxCount && key < answer) {

                answer = key;
            }
        }

        return answer;
    }
}

public class Highest_Occurring_Element_01 {

    public static void main(String[] args) {

        Solution obj = new Solution();

        int[] nums = {1, 2, 2, 3, 3, 3, 2};

        int result = obj.mostFrequentElement(nums);

        System.out.println("Highest Occurring Element = " + result);
    }
}
