27. Remove Element

Difficulty: Easy
Topic: Array, Two Pointers

Problem Statement

Given an integer array nums and an integer val, remove all occurrences of val in nums in-place.

Return the number of elements in nums which are not equal to val.

The order of the remaining elements may be changed. The first k elements of nums should contain the elements that are not equal to val.

Examples

Example 1:

text
Input: nums = [3,2,2,3], val = 3
Output: 2
nums = [2,2,_,_]


Example 2:

text
Input: nums = [0,1,2,2,3,0,4,2], val = 2
Output: 5
nums = [0,1,3,0,4,_,_,_]

Java Solution
java
class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}

Approach

We use the Two Pointer Technique.

Initialize k = 0 to track the position of valid elements.
Use a for loop to traverse the array.
Check whether nums[i] != val.
If the condition is true, copy nums[i] to nums[k].
Increment k by 1.
Finally, return k.
Dry Run

Input:

text
nums = [3, 2, 2, 3]
val = 3

Step	i	nums[i]	Condition	Action	k
1	0	3	False	Skip	0
2	1	2	True	nums[0] = 2	1
3	2	2	True	nums[1] = 2	2
4	3	3	False	Skip	2

Final Array:

text
[2, 2, _, _]


Output:

text
2

Complexity Analysis
Time Complexity: O(n) – We traverse the array only once.
Space Complexity: O(1) – We use constant extra space.
Key Concepts
Arrays
Two Pointer Technique
In-place Modification
For Loop
Conditional Statements
Important Learning
i is used to traverse the original array.
k is used to store valid elements.
Elements equal to val are skipped.
No additional array is required.
Return k as the final answer.

LeetCode: https://leetcode.com/problems/remove-element/
