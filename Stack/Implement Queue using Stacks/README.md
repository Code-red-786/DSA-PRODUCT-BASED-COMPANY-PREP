# Implement Queue using Stacks

**Difficulty:** Easy  
**Approach:** Two-Stack FIFO Simulation (`stack1` for push, `stack2` for pop/peek, `O(1)` amortized time & `O(n)` space)

## Problem Statement

Implement a first-in, first-out (FIFO) queue using only two stacks. The implemented queue should support all the functions of a normal queue (`push`, `peek`, `pop`, and `empty`).

Implement the `MyQueue` class:
1. `void push(int x)` Pushes element `x` to the back of the queue.
2. `int pop()` Removes the element from the front of the queue and returns it.
3. `int peek()` Returns the element at the front of the queue.
4. `boolean empty()` Returns `true` if the queue is empty, `false` otherwise.

**Notes:**
- You must use **only** standard operations of a stack, which means only `push to top`, `peek/pop from top`, `size`, and `is empty` operations are valid.
- Depending on your language, the stack may not be supported natively. You may simulate a stack using a list or deque (double-ended queue) as long as you use only a stack's standard operations.

### Examples

- **Example 1:**
  - **Input:** `["MyQueue", "push", "push", "peek", "pop", "empty"]`, `[[], [1], [2], [], [], []]`
  - **Output:** `[null, null, null, 1, 1, false]`
  - **Explanation:**
    ```text
    MyQueue myQueue = new MyQueue();
    myQueue.push(1); // queue is: [1]
    myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)
    myQueue.peek(); // return 1
    myQueue.pop(); // return 1, queue is [2]
    myQueue.empty(); // return false
    ```

---

## Intuition

1. **Separate incoming and outgoing stacks:**  
   Use `stack1` to hold newly pushed elements (`push(x)`) and `stack2` to serve front elements (`pop()` and `peek()`) in FIFO order.

2. **Shift only when `stack2` is empty:**  
   Because a stack is LIFO, popping from `stack1` and pushing onto `stack2` reverses the order so the oldest element sits on top of `stack2`. Only do this transfer inside `shiftStacks()` when `stack2.isEmpty()`, so existing front elements in `stack2` stay in order.

3. **Inspect without removing in `peek()`:**  
   Call `shiftStacks()` first, then return `stack2.peek()` rather than `stack2.pop()` so the front element remains available for a later `pop()`.

4. **Check both stacks in `empty()`:**  
   The queue has no remaining elements only when both `stack1.isEmpty()` and `stack2.isEmpty()` are `true`.

---

## Java Solution

```java
import java.util.Stack;

class MyQueue {
    private Stack<Integer> stack1;
    private Stack<Integer> stack2;

    public MyQueue() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }

    public void push(int x) {
        stack1.push(x);
    }

    public int pop() {
        shiftStacks();
        return stack2.pop();
    }

    public int peek() {
        shiftStacks();
        return stack2.peek();
    }

    public boolean empty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }

    private void shiftStacks() {
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
    }
}
