# 496. Next Greater Element I

- **Difficulty:** Easy
- **Pattern:** Monotonic Stack (`ArrayDeque`) + HashMap
- **Language:** Java

---

## Problem Summary

Given two distinct 0-indexed integer arrays `nums1` and `nums2` (where `nums1` is a subset of `nums2`), find for each element `x` in `nums1` the first greater element to the right of `x` in `nums2`. If no such greater element exists, return `-1` for that element.

---

## Intuition & Approach

Instead of searching to the right for each element in `nums1` repeatedly, precompute the next greater element for every number in `nums2` using a **monotonically decreasing stack** (`Deque<Integer> stack = new ArrayDeque<>()`) and store the results in a `HashMap`:

- Since elements are unique, store actual values on the stack.
- Iterate through each `num` in `nums2`:
  - While `!stack.isEmpty() && num > stack.peek()`:
    - Pop `smaller = stack.pop()`.
    - Put `(smaller -> num)` into `nextGreaterMap` because `num` is the first greater element to the right of `smaller`.
  - Push `num` onto `stack`.
- Elements left on `stack` after scanning `nums2` have no greater element to their right.
- Build the answer for `nums1` using `nextGreaterMap.getOrDefault(nums1[i], -1)`.

---

## Dry Run

Input: `nums1 = [4, 1, 2]`, `nums2 = [1, 3, 4, 2]`

| `num` in `nums2` | Stack (top at right) | Updates to `nextGreaterMap` |
| :---: | :--- | :--- |
| `1` | `[1]` | — |
| `3` | `[3]` | `3 > 1` -> pop `1`, map `1 -> 3` |
| `4` | `[4]` | `4 > 3` -> pop `3`, map `3 -> 4` |
| `2` | `[4, 2]` | `2 <= 4` -> push `2` |

Lookup for `nums1 = [4, 1, 2]`:
- `4` -> `-1` (not in map)
- `1` -> `3`
- `2` -> `-1` (not in map)

Output: `[-1, 3, -1]`

---

## Java Solution

```java
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreaterMap = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int num : nums2) {
            while (!stack.isEmpty() && num > stack.peek()) {
                nextGreaterMap.put(stack.pop(), num);
            }
            stack.push(num);
        }

        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = nextGreaterMap.getOrDefault(nums1[i], -1);
        }

        return result;
    }
}
