LeetCode 374 – Guess Number Higher or Lower

Difficulty: Easy
Topic: Binary Search
Language: Java

Problem

We are given a number n. The system picks a number between 1 and n.

We need to find the picked number using the predefined API:

java
guess(num)


The API returns:

-1 → Our guess is higher than the picked number.
1 → Our guess is lower than the picked number.
0 → Our guess is correct.
Java Solution
java
public class Solution extends GuessGame {
    public int guessNumber(int n) {

        int left = 1;
        int right = n;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            int result = guess(mid);

            if (result == 0) {
                return mid;
            }
            else if (result == -1) {
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }

        return -1;
    }
}

Approach: Binary Search
Initialize left = 1 and right = n.
Calculate the middle number.
Call guess(mid) to check the result.
If result is 0, return mid.
If result is -1, our guess is too high, so search the left half.
If result is 1, our guess is too low, so search the right half.
Repeat until the correct number is found.
Dry Run

Input:

java
n = 10;
picked = 6;

Left	Right	Mid	API Result	Action
1	10	5	1	Search right
6	10	8	-1	Search left
6	7	6	0	Found

Output: 6

Important Mistakes to Remember
1. Starting index
java
int left = 1;


Not 0, because possible picked numbers start from 1.

2. API returns integer
java
int result = guess(mid);


It returns -1, 0, or 1, not a boolean.

3. Update right correctly
java
right = mid - 1;


Because mid is already confirmed to be too high.

4. Avoid unnecessary API calls

Store the API result in a variable instead of calling guess(mid) multiple times.

Complexity Analysis
Time Complexity: O(log n) – Search space gets divided into half in every iteration.
Space Complexity: O(1) – Only a few variables are used.
Key Learning

Binary Search works by eliminating half of the search space in every iteration.

Always understand the API return values before writing the if-else conditions.
