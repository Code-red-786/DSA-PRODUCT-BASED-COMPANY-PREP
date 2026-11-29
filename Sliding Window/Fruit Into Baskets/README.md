904. Fruit Into Baskets

Difficulty: Medium
Topics: Sliding Window, Two Pointers, HashMap, Array

Problem Statement

You are given an integer array fruits, where fruits[i] represents the type of fruit produced by the ith tree.

You have only two baskets, and each basket can hold only one type of fruit.

Rules:

Each basket can contain only one type of fruit.
You can collect any number of fruits from each basket.
You can start from any tree.
You must move continuously towards the right.
You must pick exactly one fruit from every tree.
Stop when you encounter a fruit that cannot fit into either basket.

Return the maximum number of fruits you can collect.

Example 1

Input:

text
fruits = [1,2,1]


Output:

text
3


Explanation:

We can collect all three fruits because there are only two distinct fruit types.

Example 2

Input:

text
fruits = [0,1,2,2]


Output:

text
3


Explanation:

Start from index 1 and collect [1,2,2].

There are only two distinct fruit types.

Example 3

Input:

text
fruits = [1,2,3,2,2]


Output:

text
4


Explanation:

The longest valid subarray is [2,3,2,2].

It contains only two distinct fruit types.

Approach: Sliding Window + HashMap

The problem asks us to find the longest continuous subarray containing at most two distinct elements.

We use:

HashMap: Stores fruit types and their frequencies.
Left pointer: Shrinks the window when more than two fruit types exist.
Right pointer: Expands the window.
maxLen: Stores the maximum valid window length.
Algorithm
Create a HashMap to store fruit frequencies.
Initialize left = 0 and maxLen = 0.
Traverse the array using the right pointer.
Add the current fruit to the HashMap and update its frequency.
If the HashMap contains more than two distinct fruit types, shrink the window using the left pointer.
Decrease the frequency of the leftmost fruit.
If its frequency becomes zero, remove it from the HashMap.
Update the maximum window length.
Return maxLen.
Java Solution
java
import java.util.*;

class Solution {
    public int totalFruit(int[] fruits) {

        // Store fruit types and their frequencies
        Map<Integer, Integer> map = new HashMap<>();

        int maxlen = 0;
        int left = 0;

        // Expand the window using right pointer
        for (int right = 0; right < fruits.length; right++) {

            // Add current fruit and increase frequency
            map.put(fruits[right],
                map.getOrDefault(fruits[right], 0) + 1);

            // If more than 2 fruit types, shrink window
            while (map.size() > 2) {

                // Decrease frequency of leftmost fruit
                map.put(fruits[left],
                    map.get(fruits[left]) - 1);

                // Remove fruit if frequency becomes zero
                if (map.get(fruits[left]) == 0) {
                    map.remove(fruits[left]);
                }

                // Move left pointer forward
                left++;
            }

            // Update maximum window length
            maxlen = Math.max(maxlen, right - left + 1);
        }

        return maxlen;
    }
}

Important Code Logic

1. Add fruit to HashMap

java
map.put(fruits[right],
    map.getOrDefault(fruits[right], 0) + 1);


Increases the frequency of the current fruit.

2. Check basket limit

java
while (map.size() > 2)


If more than two distinct fruit types exist, shrink the window.

3. Remove fruit with zero frequency

java
if (map.get(fruits[left]) == 0) {
    map.remove(fruits[left]);
}


Removes fruit types that are no longer present in the current window.

4. Calculate maximum length

java
maxlen = Math.max(maxlen, right - left + 1);


Updates the longest valid window.

Complexity Analysis
Time Complexity: O(n) — Each element is visited at most twice.
Space Complexity: O(1) — HashMap stores at most three distinct fruit types temporarily.
Key Learnings
Sliding Window technique.
Two Pointers approach.
HashMap frequency counting.
Finding the longest subarray with at most K distinct elements.
Expanding and shrinking a window based on conditions.
Conclusion

This problem can be solved efficiently using Sliding Window and HashMap.

Time Complexity: O(n)
Space Complexity: O(1)
