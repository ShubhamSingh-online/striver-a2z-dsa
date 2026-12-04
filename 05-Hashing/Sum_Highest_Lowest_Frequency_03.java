
// Problem: 749. Sum of Highest and Lowest Frequency
// Topic: Hashing
// File: Sum_Highest_Lowest_Frequency_03.java
// Language: Java

import java.util.HashMap;
import java.util.Map;

/*
Problem Statement:
Given an array of n integers, find the sum
of the frequencies of the highest occurring
and lowest occurring numbers.

Approach:
- Create a HashMap to store element frequencies
- Traverse the array and count occurrences
- Initialize maxFreq as 0
- Initialize minFreq as Integer.MAX_VALUE
- Traverse the HashMap entries
- Update maxFreq using Math.max()
- Update minFreq using Math.min()
- Return the sum of both frequencies

Time Complexity: O(n) average
Space Complexity: O(n)
*/

class Solution {

    public int sumHighestAndLowestFrequency(int[] nums) {

        // Step 1: Count frequency of each element
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Find highest and lowest frequency
        int maxFreq = 0;
        int minFreq = Integer.MAX_VALUE;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int value = entry.getValue();

            maxFreq = Math.max(maxFreq, value);
            minFreq = Math.min(minFreq, value);
        }

        // Step 3: Return the sum
        return maxFreq + minFreq;
    }
}

public class Sum_Highest_Lowest_Frequency_03 {

    public static void main(String[] args) {

        Solution obj = new Solution();

        int[] nums = {1, 2, 2, 3, 3, 3, 4, 4};

        int result = obj.sumHighestAndLowestFrequency(nums);

        System.out.println("Sum of Highest and Lowest Frequency = " + result);
    }
}
