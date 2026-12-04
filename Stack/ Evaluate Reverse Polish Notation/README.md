# Evaluate Reverse Polish Notation

**Difficulty:** Medium  
**Approach:** Stack Postfix Evaluation (`ArrayDeque` stack, `a <op> b` operand order with `b` popped first, `O(n)` time & `O(n)` space)

## Problem Statement

You are given an array of strings `tokens` that represents an arithmetic expression in a Reverse Polish Notation.

Evaluate the expression. Return an integer that represents the value of the expression.

**Notes:**
- The valid operators are `'+'`, `'-'`, `'*'`, and `'/'`.
- Each operand may be an integer or another expression.
- The division between two integers always truncates toward zero.
- There will not be any division by zero.
- The input represents a valid arithmetic expression in a reverse polish notation.
- The answer and all the intermediate calculations can be represented in a 32-bit integer.

### Examples

- **Example 1:**
  - **Input:** `tokens = ["2","1","+","3","*"]`
  - **Output:** `9`
  - **Explanation:** `((2 + 1) * 3) = 9`

- **Example 2:**
  - **Input:** `tokens = ["4","13","5","/","+"]`
  - **Output:** `6`
  - **Explanation:** `(4 + (13 / 5)) = 6`

- **Example 3:**
  - **Input:** `tokens = ["10","6","9","3","+","-11","*","/","*","17","+","5","+"]`
  - **Output:** `22`
  - **Explanation:**
    ```text
    ((10 * (6 / ((9 + 3) * -11))) + 17) + 5
    = ((10 * (6 / (12 * -11))) + 17) + 5
    = ((10 * (6 / -132)) + 17) + 5
    = ((10 * 0) + 17) + 5
    = (0 + 17) + 5
    = 17 + 5
    = 22
    ```

---

## Intuition

1. **Push operands, evaluate on operators:**  
   Scan `tokens` left to right. When a token is a number, parse it with `Integer.parseInt(token)` and push it onto an `ArrayDeque<Integer>` stack.

2. **Preserve `a <op> b` order on pop:**  
   Because a stack is LIFO, the first `pop()` gives the right operand (`b`) and the second `pop()` gives the left operand (`a`). Compute `a <op> b` and push the result back onto the stack.

3. **Respect non-commutative order for `-` and `/`:**  
   Addition and multiplication are commutative, while subtraction (`a - b`) and division (`a / b`) depend on exact order. Java integer division truncates toward zero as required.

4. **Return the final expression value:**  
   After processing all tokens, the single remaining element on the stack is the evaluated result.

---

## Java Solution

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            switch (token) {
                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    int bSub = stack.pop();
                    int aSub = stack.pop();
                    stack.push(aSub - bSub);
                    break;
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    int bDiv = stack.pop();
                    int aDiv = stack.pop();
                    stack.push(aDiv / bDiv);
                    break;
                default:
                    stack.push(Integer.parseInt(token));
                    break;
            }
        }

        return stack.pop();
    }
}
