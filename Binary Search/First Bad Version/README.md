LeetCode 278 – First Bad Version

Difficulty: Easy
Topic: Binary Search
Language: Java

Problem

We are given n versions numbered from 1 to n.

One version is the first bad version. All versions after that are also bad.

Our task is to find the first bad version using the minimum number of API calls.

The predefined API is:

java
isBadVersion(version)


It returns:

true → Version is bad.
false → Version is good.
Java Solution
java
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            }
            else {
                left = mid + 1;
            }
        }

        return left;
    }
}

Approach: Binary Search
Initialize left = 1 and right = n.
Calculate the middle version.
Call isBadVersion(mid).
If it returns true, the middle version might be the first bad version. So update right = mid.
If it returns false, the first bad version must be after mid. So update left = mid + 1.
Continue until left == right.
Return left.
Dry Run

Input:

java
n = 5;
First bad version = 4;

Left	Right	Mid	API Result	Action
1	5	3	false	left = 4
4	5	4	true	right = 4

Now:

java
left = 4;
right = 4;


Loop stops.

Output: 4

Why while (left < right)?

We use:

java
while (left < right)


Because we are searching for the first bad version, not just any bad version.

When left == right, only one possible answer remains.

Important Logic
If the middle version is bad:
java
right = mid;


Why?

Because mid itself can be the first bad version.

If the middle version is good:
java
left = mid + 1;


Why?

Because the first bad version must be after mid.

Complexity Analysis
Time Complexity: O(log n) – We reduce the search space by half in every iteration.
Space Complexity: O(1) – We use only a few variables.
Key Learning

Remember the difference:

Condition	Right update
left <= right	right = mid - 1
left < right	right = mid

For First Bad Version, we use left < right because mid can still be the answer when it is bad.

Main takeaway: When searching for the first occurrence, don't eliminate mid if it satisfies the condition.
