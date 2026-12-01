33. Search in Rotated Sorted Array

Difficulty: Medium
Topics: Array, Binary Search

Approach: Modified Binary Search
Intuition

The given array is originally sorted in ascending order but may be rotated at an unknown index.

We need to find the target element and return its index in O(log n) time.

The main idea is that at least one half of the array is always sorted.

We identify the sorted half and check whether the target exists within that range.

Logic
Initialize left = 0 and right = nums.length - 1.
Calculate the middle index.
If nums[mid] == target, return mid.
Check whether the left half is sorted:
Condition: nums[left] <= nums[mid]
If the target lies between nums[left] and nums[mid], search the left half.
Otherwise, search the right half.
If the left half is not sorted, the right half must be sorted:
If the target lies between nums[mid] and nums[right], search the right half.
Otherwise, search the left half.
If the target is not found, return -1.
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

            if (nums[left] <= nums[mid]) {

                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }

            } else {

                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}

Example 1

Input:

text
nums = [4, 5, 6, 7, 0, 1, 2]
target = 0


Dry Run:

left	right	mid	nums[mid]	Decision
0	6	3	7	Left half sorted; search right
4	6	5	1	Right half sorted; search left
4	4	4	0	Target found

Output:

text
4

Example 2

Input:

text
nums = [4, 5, 6, 7, 0, 1, 2]
target = 3


Output:

text
-1

Complexity Analysis
Time Complexity: O(log n) – We eliminate half of the search space in every iteration.
Space Complexity: O(1) – Only constant extra variables are used.
Key Takeaways
At least one half of the rotated array is always sorted.
Identify the sorted half using nums[left] <= nums[mid].
Check whether the target belongs to the sorted range.
Eliminate the half that cannot contain the target.
Return mid if the target is found; otherwise return -1.

Pattern: Modified Binary Search – Search in Rotated Sorted Array.
