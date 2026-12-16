# 58. Length of Last Word

**Difficulty:** Easy  
**Topic:** String, String Traversal  
**Language:** Java

## Problem Description

Given a string `s` consisting of words and spaces, return the length of the last word in the string.

A word is a maximal substring consisting of non-space characters only.

## Examples

**Example 1:**

**Input:**
```text
s = "Hello World"
```

**Output:**
```text
5
```

**Explanation:** The last word is `"World"`, which has a length of 5.

**Example 2:**

**Input:**
```text
s = "   fly me   to   the moon  "
```

**Output:**
```text
4
```

**Explanation:** The last word is `"moon"`, which has a length of 4.

**Example 3:**

**Input:**
```text
s = "luf"
```

**Output:**
```text
3
```

## Approach: Reverse String Traversal

1. Initialize an index at the last character of the string.
2. Skip all trailing spaces.
3. Start counting characters when a non-space character is found.
4. Continue counting until a space or the beginning of the string is reached.
5. Return the count.

## Java Solution

```java
class Solution {
    public int lengthOfLastWord(String s) {

        int i = s.length() - 1;

        // Skip trailing spaces
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        int count = 0;

        // Count characters in the last word
        while (i >= 0 && s.charAt(i) != ' ') {
            count++;
            i--;
        }

        return count;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – In the worst case, we traverse the entire string.
- **Space Complexity:** O(1) – Only a constant amount of extra space is used.

## Key Learnings

- Reverse string traversal.
- Character checking using `charAt()`.
- Handling leading and trailing spaces.
- Using multiple while loops.
- Efficient string manipulation without extra data structures.

## Edge Cases

- String contains only one word.
- String contains multiple words.
- String has trailing spaces.
- String has leading spaces.
- String contains multiple spaces between words.

---

**LeetCode Problem:** [58. Length of Last Word](https://leetcode.com/problems/length-of-last-word/)

**Status:** Solved ✅
