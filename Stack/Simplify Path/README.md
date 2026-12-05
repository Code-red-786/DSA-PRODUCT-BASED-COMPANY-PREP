# 71. Simplify Path

- **Difficulty:** Medium
- **Pattern:** Stack / Deque (`ArrayDeque`) Path Normalization
- **Language:** Java

---

## Problem Summary

Given an absolute file path string `path` for a Unix-style file system, convert it to its simplified canonical path:

- Must start with a single `'/'`.
- Multiple consecutive slashes (`//`, `///`) collapse into a single `'/'`.
- A single dot `'.'` represents the current directory and is ignored.
- A double dot `'..'` moves up one directory to the parent directory (pops the top directory from the stack if non-empty; does nothing at root `/`).
- Must not end with `'/'` unless the canonical path is root `"/"`.
- Names like `"..."`, `".hidden"`, or `"..foo"` are regular directory/file names, not special navigation tokens.

---

## Intuition & Approach

Split `path` by `"/"` and process each token using a `Deque<String>` (`ArrayDeque`):

- If the token is empty (`""`) or `"."`, skip it.
- If the token is `".."`, pop the most recent directory from the stack (`stack.pop()`) if `!stack.isEmpty()`.
- Otherwise, push the directory/file token onto the stack (`stack.push(part)`).

Because `push()` inserts at the head (top) and `pop()` removes from the head (top), the oldest pushed directory sits at the tail (bottom). To build the path from root down to the deepest directory in order:

- If `stack.isEmpty()`, return `"/"`.
- Otherwise, loop `while (!stack.isEmpty())` and append `"/" + stack.pollLast()` to a `StringBuilder`.

---

## Dry Run

Input: `path = "/a/./b/../../c/"`  
Tokens from `path.split("/")`: `["", "a", ".", "b", "..", "..", "c"]`

*(In `ArrayDeque` with `push()`, `head` = top/LIFO, `tail` = bottom/oldest; shown as `[head ... tail]`)*

| Token | Action | Deque State (`[head ... tail]`) |
| :---: | :--- | :---: |
| `""` | Skip (empty) | `[]` |
| `"a"` | `push("a")` | `["a"]` |
| `"."` | Skip (current dir) | `["a"]` |
| `"b"` | `push("b")` | `["b", "a"]` |
| `".."` | `pop()` -> removes `"b"` | `["a"]` |
| `".."` | `pop()` -> removes `"a"` | `[]` |
| `"c"` | `push("c")` | `["c"]` |

Building output with `pollLast()`:
1. `stack.pollLast()` -> `"c"` -> `sb` becomes `"/c"`
2. Stack is empty -> return **`"/c"`**.

---

## Java Solution

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        String[] parts = path.split("/");

        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.push(part);
            }
        }

        if (stack.isEmpty()) {
            return "/";
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append("/").append(stack.pollLast());
        }

        return sb.toString();
    }
}
