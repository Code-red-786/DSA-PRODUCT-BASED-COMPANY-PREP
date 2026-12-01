852. Peak Index in a Mountain Array

Difficulty: Medium
Topics: Binary Search, Array

Approach: Binary Search
Intuition

A mountain array first increases and then decreases.

We need to find the index of the maximum element (peak).

Instead of using linear search, we use Binary Search to achieve O(log n) time complexity.

Logic
Initialize left = 0 and right = arr.length - 1.
Calculate the middle index.
Compare arr[mid] with arr[mid + 1].
If arr[mid] < arr[mid + 1]:
We are on the ascending side.
Move right: left = mid + 1.
Otherwise:
We are on the descending side or at the peak.
Move left: right = mid.
When left == right, the peak index is found.
Return left.
Java Solution
java
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < arr[mid + 1]) {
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
arr = [0, 2, 5, 3, 1]


Dry Run:

left	right	mid	Comparison	Update
0	4	2	5 > 3	right = 2
0	2	1	2 < 5	left = 2

Now left == right == 2.

Output:

text
2

Complexity Analysis
Time Complexity: O(log n) – Search space is reduced by half in every iteration.
Space Complexity: O(1) – Uses only constant extra space.
Key Takeaways
Use while (left < right).
Compare arr[mid] with arr[mid + 1].
Ascending side → left = mid + 1.
Descending side → right = mid.
Return left when the loop ends.

Pattern: Binary Search – Find Peak Element.
