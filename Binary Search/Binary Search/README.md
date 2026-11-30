LeetCode 704 – Binary Search

Difficulty: Easy
Topic: Binary Search
Language: Java

Problem

Given a sorted integer array nums and an integer target, find the index of the target.

If the target exists, return its index.
If the target does not exist, return -1.

We must solve the problem in O(log n) time complexity.

Java Solution
java
class Solution {
    public int search(int[] nums, int target) {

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

        return -1;
    }
}

Approach: Binary Search

Since the array is sorted, we use Binary Search.

Initialize left = 0 and right = nums.length - 1.
Calculate the middle index.
Compare nums[mid] with the target.
If both are equal, return mid.
If nums[mid] is smaller than the target, search the right half.
If nums[mid] is greater than the target, search the left half.
If the loop finishes without finding the target, return -1.
Dry Run

Input:

java
nums = [-1, 0, 3, 5, 9, 12]
target = 9

Left	Right	Mid	nums[mid]	Action
0	5	2	3	Search right
3	5	4	9	Target found

Output: 4

Important Logic
1. Middle index
java
int mid = left + (right - left) / 2;


Finds the middle index without risking integer overflow from left + right.

2. Search right half
java
if (nums[mid] < target) {
    left = mid + 1;
}


If the middle element is smaller than the target, the target must be on the right side.

3. Search left half
java
else {
    right = mid - 1;
}


If the middle element is greater than the target, search the left side.

4. Target not found
java
return -1;


If the search range becomes empty, the target does not exist.

Complexity Analysis
Time Complexity: O(log n) – Search space is divided into half in every iteration.
Space Complexity: O(1) – Only a few variables are used.
Key Learning

Remember:

left = mid + 1 → Search right.
right = mid - 1 → Search left.
return mid → Target found.
return -1 → Target not found.

Important: Binary Search works efficiently when the array is sorted.
