# Min Stack

**Difficulty:** Medium  
**Approach:** Dual-Stack Minimum Tracking (`stack` + `minStack` with `<=` and `.intValue()` for safe duplicate/large-integer handling, `O(1)` time per operation & `O(n)` space)

## Problem Statement

Design a stack that supports `push`, `pop`, `top`, and retrieving the minimum element in constant time.

Implement the `MinStack` class:
1. `MinStack()` initializes the stack object.
2. `void push(int value)` pushes the element `value` onto the stack.
3. `void pop()` removes the element on the top of the stack.
4. `int top()` gets the top element of the stack.
5. `int getMin()` retrieves the minimum element in the stack.

You must implement a solution with `O(1)` time complexity for each function.

### Examples

- **Example 1:**
  - **Input:** `["MinStack","push","push","push","getMin","pop","top","getMin"]`, `[[],[-2],[0],[-3],[],[],[],[]]`
  - **Output:** `[null,null,null,null,-3,null,0,-2]`
  - **Explanation:**
    ```text
    MinStack minStack = new MinStack();
    minStack.push(-2);
    minStack.push(0);
    minStack.push(-3);
    minStack.getMin(); // return -3
    minStack.pop();
    minStack.top();    // return 0
    minStack.getMin(); // return -2
    ```

---

## Intuition

1. **Track running minimums with a secondary stack:**  
   Keep `stack` for all pushed values and `minStack` so its top always holds the current minimum across the remaining elements.

2. **Use `<=` on `push(value)` for duplicate minimums:**  
   Push `value` onto `stack`. Push onto `minStack` when `minStack.isEmpty()` or `value <= minStack.peek().intValue()`. Using `<=` ensures duplicate minimum values are recorded independently so popping one does not erase the other.

3. **Sync `pop()` with `.intValue()` comparison:**  
   Pop from `stack` into `removed`. Compare `removed == minStack.peek().intValue()` using primitive `int` comparison so values outside Java's `Integer` cache (`-128` to `127`) do not suffer reference comparison mismatches; pop from `minStack` when they match.

4. **Constant-time `top()` and `getMin()`:**  
   `top()` returns `stack.peek()` and `getMin()` returns `minStack.peek()`, both in `O(1)` time.

---

## Java Solution

```java
import java.util.Stack;

class MinStack {

    private Stack<Integer> stack;
    private Stack<Integer> minstack;

    public MinStack() {
        stack = new Stack<>();
        minstack = new Stack<>();
    }

    public void push(int value) {
        stack.push(value);
        if (minstack.isEmpty() || value <= minstack.peek().intValue()) {
            minstack.push(value);
        }
    }

    public void pop() {
        int removed = stack.pop();
        if (removed == minstack.peek().intValue()) {
            minstack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minstack.peek();
    }
}
