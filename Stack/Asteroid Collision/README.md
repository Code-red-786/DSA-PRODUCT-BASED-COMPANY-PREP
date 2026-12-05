# 735. Asteroid Collision

- **Difficulty:** Medium
- **Pattern:** Stack (`ArrayDeque`) Simulation
- **Language:** Java

---

## Problem Summary

Given an array `asteroids` representing asteroids in a row where the sign indicates direction (`positive` = moving right `->`, `negative` = moving left `<-`) and the absolute value indicates size, return the state of the asteroids after all collisions. Asteroids moving in the same direction never collide; a collision only happens when a right-moving asteroid (`> 0`) is followed by a left-moving asteroid (`< 0`). Smaller asteroids explode; equal-sized colliding asteroids both explode.

---

## Intuition & Approach

Process `asteroids` left-to-right using a stack (`Deque<Integer> stack = new ArrayDeque<>()`):

- Assume the current asteroid `curr` is `alive = true`.
- A collision can only happen when `curr < 0` (moving left) and the stack top is `> 0` (moving right):
  - While `alive && curr < 0 && !stack.isEmpty() && stack.peek() > 0`:
    - If `stack.peek() < -curr`: the right-moving asteroid on top is smaller and explodes (`stack.pop()`). Keep `alive = true` so `curr` can continue colliding with earlier right-moving asteroids.
    - Else if `stack.peek() == -curr`: both have the same size and explode (`stack.pop()`, `alive = false`).
    - Else (`stack.peek() > -curr`): `curr` is smaller and explodes (`alive = false`).
- After the `while` loop, if `alive` is still `true`, push `curr` onto `stack`.
- Finally, pop elements from `stack` into `res` from `res.length - 1` down to `0` to preserve left-to-right order.

---

## Dry Run

Input: `asteroids = [3, 5, -6, 2, -1, 4]` (stack top is on the right)

| `curr` | `alive` at start | Collision / Stack Steps | Stack after step | `alive` at end |
| :---: | :---: | :--- | :---: | :---: |
| `3` | `true` | `3 > 0` -> push `3` | `[3]` | `true` |
| `5` | `true` | `5 > 0` -> push `5` | `[3, 5]` | `true` |
| `-6` | `true` | `5 < 6` -> pop `5`; `3 < 6` -> pop `3`; stack empty -> push `-6` | `[-6]` | `true` |
| `2` | `true` | `2 > 0` -> push `2` | `[-6, 2]` | `true` |
| `-1` | `true` | Top `2 > 0`, `2 > 1` -> `-1` explodes (`alive = false`) | `[-6, 2]` | `false` |
| `4` | `true` | `4 > 0` -> push `4` | `[-6, 2, 4]` | `true` |

Popping from stack into `res[2..0]` gives `[-6, 2, 4]`.

---

## Java Solution

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int curr : asteroids) {
            boolean alive = true;

            while (alive && curr < 0 && !stack.isEmpty() && stack.peek() > 0) {
                if (stack.peek() < -curr) {
                    stack.pop();
                } else if (stack.peek() == -curr) {
                    stack.pop();
                    alive = false;
                } else {
                    alive = false;
                }
            }

            if (alive) {
                stack.push(curr);
            }
        }

        int[] res = new int[stack.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }

        return res;
    }
}
