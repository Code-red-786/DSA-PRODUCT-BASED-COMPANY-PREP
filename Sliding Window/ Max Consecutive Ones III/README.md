1004. Max Consecutive Ones III

Difficulty: Medium
Topics: Sliding Window, Two Pointers, Array

Problem Statement

You are given a binary array nums and an integer k.

You can flip at most k zeros into ones.

Return the maximum number of consecutive ones in the array after performing at most k flips.

Example 1

Input:

text
nums = [1,1,1,0,0,0,1,1,1,1,0]
k = 2


Output:

text
6


Explanation:

Flip two zeros into ones to obtain a longest continuous subarray of 6 ones.

Example 2

Input:

text
nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1]
k = 3


Output:

text
10


Explanation:

Flip at most three zeros to get 10 consecutive ones.

Approach: Sliding Window + Two Pointers

We use the Sliding Window technique to find the longest subarray containing at most k zeros.

Variables
left: Starting index of the current window.
right: Ending index of the current window.
zeros: Number of zeros in the current window.
maxLen: Maximum valid window length.
Algorithm
Initialize left = 0, zeros = 0, and maxLen = 0.
Traverse the array using the right pointer.
If the current element is zero, increment zeros.
If zeros > k, shrink the window from the left.
If the leftmost element is zero, decrement zeros.
Move the left pointer forward.
Update the maximum window length.
Return maxLen.
Java Solution
java
class Solution {
    public int longestOnes(int[] nums, int k) {

        int left = 0;
        int zeros = 0;
        int maxLen = 0;

        // Expand the window using right pointer
        for (int right = 0; right < nums.length; right++) {

            // Count zeros in the current window
            if (nums[right] == 0) {
                zeros++;
            }

            // Shrink window if zeros exceed k
            while (zeros > k) {

                // If leftmost element is zero, decrease count
                if (nums[left] == 0) {
                    zeros--;
                }

                // Move left pointer forward
                left++;
            }

            // Update maximum window length
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}

Important Code Logic
1. Count zeros
java
if (nums[right] == 0) {
    zeros++;
}


Increases the zero count when the right pointer encounters zero.

2. Check the window condition
java
while (zeros > k)


If the number of zeros exceeds k, shrink the window.

3. Remove the leftmost element
java
if (nums[left] == 0) {
    zeros--;
}
left++;


Decreases the zero count when removing a zero from the window.

4. Calculate maximum length
java
maxLen = Math.max(maxLen, right - left + 1);


Updates the longest valid window length.

Complexity Analysis
Time Complexity: O(n) — Each pointer moves through the array at most once.
Space Complexity: O(1) — Only a few variables are used.
Key Learnings
Sliding Window technique.
Two Pointers approach.
Finding the longest continuous subarray.
Maintaining a count of zeros.
Handling at most K replacements.
Expanding and shrinking windows based on conditions.
Conclusion

This problem can be efficiently solved using the Sliding Window technique with two pointers.

Time Complexity: O(n)
Space Complexity: O(1)

Important Pattern: When finding the longest subarray after changing at most K elements, maintain a sliding window with at most K invalid elements.
