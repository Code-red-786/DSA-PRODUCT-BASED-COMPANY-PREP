# 7. Reverse Integer

**Difficulty:** Medium  
**Topic:** Math

## Problem Statement

Given a signed 32-bit integer `x`, return `x` with its digits reversed.

If reversing the integer causes it to go outside the signed 32-bit integer range `[-2³¹, 2³¹ - 1]`, return `0`.

**Note:** The environment does not allow storing 64-bit integers.

## Examples

**Example 1:**
```text
Input: x = 123
Output: 321
```

**Example 2:**
```text
Input: x = -123
Output: -321
```

**Example 3:**
```text
Input: x = 120
Output: 21
```

## Java Solution

```java
class Solution {
    public int reverse(int x) {
        int rev = 0;

        while (x != 0) {
            int digit = x % 10;
            x = x / 10;

            if (rev > Integer.MAX_VALUE / 10 ||
                (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (rev < Integer.MIN_VALUE / 10 ||
                (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            rev = rev * 10 + digit;
        }

        return rev;
    }
}
```

## Approach

1. Initialize `rev = 0` to store the reversed number.
2. Extract the last digit using `x % 10`.
3. Remove the last digit using `x / 10`.
4. Check whether adding the digit will cause integer overflow or underflow.
5. If overflow occurs, return `0`.
6. Otherwise, update the reversed number using `rev = rev * 10 + digit`.
7. Repeat until `x` becomes `0`.

## Complexity Analysis

- **Time Complexity:** O(log₁₀ N) – Each digit is processed once.
- **Space Complexity:** O(1) – Constant extra space is used.

## Key Concepts

- Mathematics
- Modulo Operator (`%`)
- Integer Division (`/`)
- 32-bit Integer Overflow
- While Loop

## Important Learning

Integer overflow must be checked before performing the multiplication and addition. Since the problem does not allow using `long`, we use `Integer.MAX_VALUE` and `Integer.MIN_VALUE` to handle overflow safely.

**LeetCode:** [7. Reverse Integer](https://leetcode.com/problems/reverse-integer/)
