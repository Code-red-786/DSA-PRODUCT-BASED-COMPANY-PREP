# 28. Find the Index of the First Occurrence in a String

**Difficulty:** Easy  
**Topic:** String, Two Pointers, String Matching  
**Language:** Java

## Problem Description

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`.

If `needle` is not part of `haystack`, return `-1`.

## Example

**Input:**
```text
haystack = "sadbutsad"
needle = "sad"
```

**Output:**
```text
0
```

**Explanation:**

The substring `"sad"` occurs at indices `0` and `6`. The first occurrence is at index `0`.

## Approach: Brute Force (String Matching)

1. Calculate the lengths of both strings.
2. Iterate through `haystack` up to `n - m`.
3. For every starting index, compare characters of `haystack` with `needle`.
4. If all characters match, return the current index.
5. If no match is found, return `-1`.

## Java Solution

```java
class Solution {
    public int strStr(String haystack, String needle) {

        int n = haystack.length();
        int m = needle.length();

        for (int i = 0; i <= n - m; i++) {

            int j = 0;

            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }

            if (j == m) {
                return i;
            }
        }

        return -1;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n × m) – In the worst case, we compare up to `m` characters at each possible starting position.
- **Space Complexity:** O(1) – No additional data structures are used.

## Key Learnings

- String traversal using loops.
- Character comparison using `charAt()`.
- Substring matching.
- Understanding nested loops.
- Optimizing the search boundary using `n - m`.

## Edge Cases

- Needle occurs at the beginning.
- Needle occurs at the end.
- Needle is not present.
- Both strings are equal.
- Needle is longer than haystack.

---

**LeetCode Problem:** [28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)

**Status:** Solved ✅
