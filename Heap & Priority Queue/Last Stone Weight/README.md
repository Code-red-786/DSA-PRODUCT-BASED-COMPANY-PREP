# 1046. Last Stone Weight

- **Platform:** LeetCode
- **Difficulty:** Easy
- **Topic:** Array, Heap (Priority Queue)
- **Language:** Java

---

## Problem Statement

You are given an array of integers `stones` where `stones[i]` is the weight of the `i`-th stone.

On each turn, choose the heaviest two stones and smash them together. Suppose the heaviest two stones have weights `x` and `y` with `x <= y`:
- If `x == y`, both stones are destroyed.
- If `x != y`, the stone of weight `x` is destroyed, and the stone of weight `y` gets the new weight `y - x`.

At most one stone remains at the end. Return the weight of the last remaining stone, or `0` if none remain.

---

## Core Intuition

- A **Max-Heap** (`new PriorityQueue<>(Collections.reverseOrder())`) keeps the heaviest stone at the top in $\mathcal{O}(\log n)$ time.
- While at least two stones remain (`max.size() > 1`):
  - Pop the heaviest (`x`) and second heaviest (`y`) stones (`x >= y` in a Max-Heap).
  - If `x != y`, push the remainder `x - y` back into the heap.
- Once the loop ends (`max.size() <= 1`), return `0` if the heap is empty, or `max.peek()` for the last stone.

---

## Dry Run

**Input:** `stones = [2, 7, 4, 1, 8, 1]`

Initial Max-Heap: `[8, 7, 4, 2, 1, 1]`

1. `max.size() = 6 > 1`: `x = 8`, `y = 7` → `8 != 7` → push `1` → heap `[4, 2, 1, 1, 1]`
2. `max.size() = 5 > 1`: `x = 4`, `y = 2` → `4 != 2` → push `2` → heap `[2, 1, 1, 1]`
3. `max.size() = 4 > 1`: `x = 2`, `y = 1` → `2 != 1` → push `1` → heap `[1, 1, 1]`
4. `max.size() = 3 > 1`: `x = 1`, `y = 1` → `1 == 1` → both destroyed → heap `[1]`

Loop stops (`size = 1`). `max.isEmpty()` is `false` → returns `max.peek()` = `1`.

**Output:** `1`

---

## Java Implementation

```java
import java.util.Collections;
import java.util.PriorityQueue;

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());

        for (int stone : stones) {
            max.offer(stone);
        }

        while (max.size() > 1) {
            int x = max.poll();
            int y = max.poll();

            if (x != y) {
                max.offer(x - y);
            }
        }

        if (max.isEmpty()) {
            return 0;
        }
        return max.peek();
    }
}
```

---

## Complexity Analysis

- **Time Complexity:** $\mathcal{O}(n \log n)$, where $n$ is the number of stones. Building the heap takes $\mathcal{O}(n \log n)$, and up to $n - 1$ turns each do a constant number of $\mathcal{O}(\log n)$ heap operations.
- **Space Complexity:** $\mathcal{O}(n)$ to store all stone weights in the `PriorityQueue`.

---

## Edge Cases & Pitfalls

- **Use `while (max.size() > 1)` instead of `if`:** Smashing must repeat until at most one stone remains.
- **Keep `x` and `y` in the `while` loop scope:** Avoid referencing variables outside the block where they are declared.
- **All stones destroyed:** When all equal pairs cancel out (e.g., `[2, 2]`), the heap becomes empty and returns `0`.
