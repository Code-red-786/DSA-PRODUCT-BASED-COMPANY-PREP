162. Find Peak Element

Difficulty: Medium
Topic: Binary Search
Time Complexity: O(log n)
Space Complexity: O(1)

Approach: Binary Search
Intuition

We need to find a peak element whose neighboring elements are smaller.

Instead of checking every element using linear search, we use Binary Search to achieve O(log n).

Logic
Initialize left = 0 and right = nums.length - 1.
Calculate the middle index.
Compare nums[mid] with nums[mid + 1].
If nums[mid] < nums[mid + 1]:
We are in the ascending part.
Move right: left = mid + 1.
Otherwise:
We are in the descending part or at the peak.
Move left: right = mid.
When left == right, we have found the peak index.
Java Solution
java
class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] < nums[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}

Example

Input:

text
nums = [1, 2, 3, 1]


Dry Run:

left	right	mid	Decision
0	3	1	2 < 3 → left = 2
2	3	2	3 > 1 → right = 2

Now left == right == 2.

Output:

text
2

Complexity Analysis
Time Complexity: O(log n) – We eliminate half of the search space in every iteration.
Space Complexity: O(1) – Only constant extra variables are used.
Key Takeaways
Use while (left < right).
Compare nums[mid] with nums[mid + 1].
Ascending side → left = mid + 1.
Descending side → right = mid.
Return left because eventually left == right at the peak.

Pattern: Binary Search on Peak Element.
