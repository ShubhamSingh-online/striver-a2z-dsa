
// Problem: 742. Second Highest Occurring Element
// Topic: Hashing
// File: Second_Highest_Occurring_Element_02.java
// Language: Java

import java.util.HashMap;
import java.util.Map;

/*
Problem Statement:
Given an array of n integers, find the second
most frequent element.

If multiple elements have the second-highest
frequency, return the smallest among them.

If no second-highest frequency exists, return -1.

Approach:
- Create a HashMap to store element frequencies
- Traverse the array and count occurrences
- Initialize highest and secondHighest as 0
- Traverse the HashMap:
    - Update highest if a greater frequency is found
    - Update secondHighest if a frequency is
      smaller than highest but greater than secondHighest
- If secondHighest is 0, return -1
- Traverse the HashMap again
- Find the smallest element having secondHighest frequency
- Return the answer

Time Complexity: O(n) average
Space Complexity: O(n)
*/

class Solution {

    public int secondMostFrequentElement(int[] nums) {

        // Step 1: Count frequency of each element
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Find highest and second-highest frequency
        int highest = 0;
        int secondHighest = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int key = entry.getKey();
            int value = entry.getValue();

            if (value > highest) {

                secondHighest = highest;
                highest = value;

            } else if (value < highest && value > secondHighest) {

                secondHighest = value;
            }
        }

        // Step 3: Check if second-highest frequency exists
        if (secondHighest == 0) {

            return -1;
        }

        // Step 4: Find the smallest element with second-highest frequency
        int answer = Integer.MAX_VALUE;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int key = entry.getKey();
            int value = entry.getValue();

            if (value == secondHighest) {

                answer = Math.min(answer, key);
            }
        }

        return answer;
    }
}

public class Second_Highest_Occurring_Element_02 {

    public static void main(String[] args) {

        Solution obj = new Solution();

        int[] nums = {1, 1, 2, 2, 2, 3, 3, 4};

        int result = obj.secondMostFrequentElement(nums);

        System.out.println("Second Highest Occurring Element = " + result);
    }
}
