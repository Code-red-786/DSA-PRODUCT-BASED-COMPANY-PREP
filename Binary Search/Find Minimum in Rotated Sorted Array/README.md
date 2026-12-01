153. Find Minimum in Rotated Sorted Array

Difficulty: Medium
Topics: Array, Binary Search

Approach: Binary Search
Intuition

The given array is originally sorted in ascending order but may be rotated.

We need to find the minimum element in O(log n) time.

Instead of checking every element, we use Binary Search to eliminate half of the search space in each iteration.

Logic
Initialize left = 0 and right = nums.length - 1.
Calculate the middle index.
Compare nums[mid] with nums[right].
If nums[mid] > nums[right]:
The minimum element is in the right half.
Update left = mid + 1.
Otherwise:
The minimum element is in the left half, including mid.
Update right = mid.
Continue until left == right.
Return nums[left].
Java Solution
java
class Solution {
    public int findMin(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return nums[left];
    }
}

Example

Input:

text
nums = [4, 5, 6, 7, 0, 1, 2]


Dry Run:

left	right	mid	Comparison	Update
0	6	3	7 > 2	left = 4
4	6	5	1 < 2	right = 5
4	5	4	0 < 1	right = 4

Now left == right == 4.

Output:

text
0

Complexity Analysis
Time Complexity: O(log n) – Search space is reduced by half in every iteration.
Space Complexity: O(1) – Uses only constant extra space.
Key Takeaways
Compare nums[mid] with nums[right].
If nums[mid] > nums[right], move right.
Otherwise, keep mid and move left.
Use while (left < right).
Return nums[left] when the loop ends.

Pattern: Binary Search – Find Minimum in Rotated Sorted Array.
