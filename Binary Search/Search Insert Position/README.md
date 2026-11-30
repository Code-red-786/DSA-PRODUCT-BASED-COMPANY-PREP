LeetCode 35 – Search Insert Position

Difficulty: Easy
Topic: Binary Search
Language: Java

Problem

Given a sorted array of distinct integers and a target value:

If the target exists, return its index.
If the target does not exist, return the index where it should be inserted to maintain sorted order.

We must solve the problem in O(log n) time complexity.

Java Solution
java
class Solution {
    public int searchInsert(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return left;
    }
}

Approach: Binary Search

Since the array is sorted, we use Binary Search to find the target or its correct insertion position.

Initialize left = 0 and right = nums.length - 1.
Calculate the middle index.
If nums[mid] == target, return mid.
If nums[mid] < target, search the right half by updating left = mid + 1.
If nums[mid] > target, search the left half by updating right = mid - 1.
When the loop ends, return left.
Dry Run

Input:

java
nums = [1, 3, 5, 6]
target = 2

Left	Right	Mid	nums[mid]	Action
0	3	1	3	Search left
0	0	0	1	Search right

After the second iteration:

java
left = 1;
right = 0;


Loop stops because left > right.

Output: 1

Important Logic
1. Find the middle index
java
int mid = left + (right - left) / 2;


Calculates the middle index safely.

2. Search right half
java
if (nums[mid] < target) {
    left = mid + 1;
}


If the middle element is smaller than the target, search the right side.

3. Search left half
java
else {
    right = mid - 1;
}


If the middle element is greater than the target, search the left side.

4. Return left
java
return left;


This is the most important part of this problem.

When the loop ends, left automatically points to the correct insertion position.

It handles all cases:

Target already exists → Return its index.
Target is between elements → Return the correct insertion index.
Target is smaller than all elements → Return 0.
Target is greater than all elements → Return nums.length.
Complexity Analysis
Time Complexity: O(log n) – Search space is divided into half in every iteration.
Space Complexity: O(1) – Only a few variables are used.
Key Learning

Remember the difference:

Problem	Return statement
Binary Search (704)	return -1 if not found
Search Insert Position (35)	return left if not found

Main takeaway: In Search Insert Position, left represents the correct position where the target should be inserted after the binary search ends.
