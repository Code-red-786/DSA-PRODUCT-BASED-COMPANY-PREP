# 9. Palindrome Number

**Difficulty:** Easy  
**Topic:** Math

## Problem Statement

Given an integer `x`, return `true` if `x` is a palindrome, and `false` otherwise.

A palindrome number reads the same forward and backward.

## Examples

**Example 1:**
```text
Input: x = 121
Output: true
Explanation: 121 reads the same from left to right and right to left.
```

**Example 2:**
```text
Input: x = -121
Output: false
Explanation: Reading backward gives 121-, which is not the same.
```

**Example 3:**
```text
Input: x = 10
Output: false
```

## Approach: Reverse Half of the Number

1. If the number is negative, return `false`.
2. If the number ends with zero and is not zero itself, return `false`.
3. Reverse only the second half of the number using `% 10` and `/ 10`.
4. Stop when the reversed half becomes greater than or equal to the remaining half.
5. For even-length numbers, compare both halves.
6. For odd-length numbers, remove the middle digit using `reversed / 10` before comparing.

## Java Solution

```java
class Solution {
    public boolean isPalindrome(int x) {

        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversed = 0;

        while (x > reversed) {
            int digit = x % 10;
            reversed = reversed * 10 + digit;
            x = x / 10;
        }

        return x == reversed || x == reversed / 10;
    }
}
```

## Dry Run

**Input:** `x = 1221`

| Iteration | Digit | Reversed | Remaining x |
|---|---:|---:|---:|
| Initial | - | 0 | 1221 |
| 1 | 1 | 1 | 122 |
| 2 | 2 | 12 | 12 |

Now `x > reversed` becomes false.

Comparison:
```text
x == reversed
12 == 12
true
```

**Output:** `true`

## Complexity Analysis

- **Time Complexity:** `O(log10(x))` – We process approximately half of the digits.
- **Space Complexity:** `O(1)` – We use only a constant amount of extra space.

## Key Concepts Learned

- Modulo operator (`%`) to extract digits.
- Division (`/`) to remove digits.
- Number reversal.
- Two-half comparison.
- Handling negative numbers and trailing zeros.
- Avoiding integer overflow by reversing only half the number.

## Edge Cases

| Input | Output |
|---|---|
| 121 | true |
| -121 | false |
| 10 | false |
| 0 | true |
| 1221 | true |
| 123 | false |

**LeetCode Problem:** [Palindrome Number](https://leetcode.com/problems/palindrome-number/)
