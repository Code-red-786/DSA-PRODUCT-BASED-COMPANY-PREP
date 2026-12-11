# 295. Find Median from Data Stream

- **Platform:** LeetCode
- **Difficulty:** Hard
- **Topic:** Two Pointers, Design, Sorting, Heap (Priority Queue), Data Stream
- **Language:** Java

---

## Problem Statement

The **median** is the middle value in an ordered integer list. If the size of the list is even, there is no middle value, and the median is the mean of the two middle values.

- For example, for `arr = [2, 3, 4]`, the median is `3`.
- For example, for `arr = [2, 3]`, the median is `(2 + 3) / 2 = 2.5`.

Implement the `MedianFinder` class:

- `MedianFinder()` initializes the `MedianFinder` object.
- `void addNum(int num)` adds the integer `num` from the data stream to the data structure.
- `double findMedian()` returns the median of all elements so far. Answers within `10^-5` of the actual answer will be accepted.

---

## Core Intuition

- Split the stream into two logical halves around the median:
  - **`left` (Max-Heap):** Holds the smaller half of numbers so `left.peek()` gives the **largest** number on the left side (adjacent to the median).
  - **`right` (Min-Heap):** Holds the larger half of numbers so `right.peek()` gives the **smallest** number on the right side (adjacent to the median).
- **Order Invariant (`max(left) <= min(right)`):** In `addNum(num)`, push to `left` first and immediately move `left.poll()` to `right`. This guarantees the largest candidate in `left` is routed to `right` if it belongs in the larger half.
- **Size Invariant (`left.size() == right.size()` or `left.size() == right.size() + 1`):** If `right.size() > left.size()`, pop the smallest from `right` and push to `left`. Thus `left` either ties `right` or holds one extra element.
- **Median Lookup:**
  - If `left.size() > right.size()`, the odd middle element is `left.peek()`.
  - Otherwise, sizes are equal, so the median is `(left.peek() + right.peek()) / 2.0`.

---

## Dry Run

**Operations:** `["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]`  
**Arguments:** `[[], [1], [2], [], [3], []]`

1. **`MedianFinder()`**
   - `left` (Max-Heap): `[]`, `right` (Min-Heap): `[]`

2. **`addNum(1)`**
   - `left.offer(1)` → `left = [1]`
   - `right.offer(left.poll())` → `left = []`, `right = [1]`
   - `right.size() > left.size()` (`1 > 0`) → `left.offer(right.poll())` → `left = [1]`, `right = []`

3. **`addNum(2)`**
   - `left.offer(2)` → `left = [2, 1]`
   - `right.offer(left.poll())` → `left = [1]`, `right = [2]`
   - `right.size() > left.size()` (`1 > 1` is `false`) → `left = [1]`, `right = [2]`

4. **`findMedian()`**
   - Sizes equal (`1 == 1`) → `(1 + 2) / 2.0` = **`1.5`**

5. **`addNum(3)`**
   - `left.offer(3)` → `left = [3, 1]`
   - `right.offer(left.poll())` → `left = [1]`, `right = [2, 3]`
   - `right.size() > left.size()` (`2 > 1` is `true`) → `left.offer(right.poll())` → `left = [2, 1]`, `right = [3]`

6. **`findMedian()`**
   - `left.size() > right.size()` (`2 > 1`) → returns `(double) left.peek()` = **`2.0`**

**Output:** `[null, null, null, 1.5, null, 2.0]`

---

## Java Implementation

```java
import java.util.Collections;
import java.util.PriorityQueue;

class MedianFinder {
    // Max-Heap for the smaller half (largest of smaller half at top)
    private PriorityQueue<Integer> left;
    // Min-Heap for the larger half (smallest of larger half at top)
    private PriorityQueue<Integer> right;

    public MedianFinder() {
        left = new PriorityQueue<>(Collections.reverseOrder());
        right = new PriorityQueue<>();
    }

    public void addNum(int num) {
        left.offer(num);
        right.offer(left.poll());

        if (right.size() > left.size()) {
            left.offer(right.poll());
        }
    }

    public double findMedian() {
        if (left.size() > right.size()) {
            return (double) left.peek();
        }
        return (left.peek() + right.peek()) / 2.0;
    }
}
```

---

## Complexity Analysis

- **`addNum(int num)` Time Complexity:** $\mathcal{O}(\log n)$, where $n$ is the number of elements added so far. Each `offer()` and `poll()` on a heap of size at most $n$ takes $\mathcal{O}(\log n)$ time.
- **`findMedian()` Time Complexity:** $\mathcal{O}(1)$, since it only reads `peek()` and performs arithmetic.
- **Space Complexity:** $\mathcal{O}(n)$ to store all $n$ stream elements across `left` and `right`.

---

## Edge Cases & Pitfalls

- **Integer division vs. `2.0`:** Always divide by `2.0` (not `2`) when averaging the two middle elements so fractional medians like `1.5` or `2.5` do not truncate.
- **Why `left` uses `Collections.reverseOrder()`:** In the smaller half, the value closest to the median is the **maximum** element, which belongs at the root of `left`.
- **Maintaining `left.size() >= right.size()`:** Rebalancing when `right.size() > left.size()` ensures `left` holds the extra element on odd counts, keeping `findMedian()` simple and consistent.
