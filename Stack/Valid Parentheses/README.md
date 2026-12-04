# Valid Parentheses

**Difficulty:** Easy  
**Approach:** Stack Matching with Index Scan (`s.charAt(i)`, `O(n)` time & space)

## Problem Statement

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:
1. Open brackets must be closed by the same type of brackets.
2. Open brackets must be closed in the correct order.
3. Every close bracket has a corresponding open bracket of the same type.

### Examples

* **Example 1:**
  * **Input:** `s = "()"`
  * **Output:** `true`

* **Example 2:**
  * **Input:** `s = "()[]{}"`
  * **Output:** `true`

* **Example 3:**
  * **Input:** `s = "(]"`
  * **Output:** `false`

* **Example 4:**
  * **Input:** `s = "([)]"`
  * **Output:** `false`

---

## Intuition

1. **Last opened closes first (LIFO):**  
   When an opening bracket arrives (`'('`, `'['`, `'{'`), push it onto a `Stack<Character>` so the most recent unclosed bracket sits on top.

2. **Index scan avoids extra array copy:**  
   Reading characters via `s.charAt(i)` inside a standard `for` loop checks each character directly without allocating an extra `char[]` array via `s.toCharArray()`.

3. **Validate on every closing bracket:**  
   When a closing bracket arrives:
   * If the stack is empty, there is no matching opening bracket -> return `false`.
   * Otherwise, pop `top` and verify that it matches the current closing bracket (`')'` with `'('`, `'}'` with `'{'`, `']'` with `'['`). If it does not match -> return `false`.

4. **Check leftover open brackets at the end:**  
   After the loop finishes, return `stack.isEmpty()` so unclosed brackets like `"((("` return `false`.

---

## Java Solution

```java
import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
