# 973. K Closest Points to Origin

- **Platform:** LeetCode
- **Difficulty:** Medium
- **Topic:** Array, Math, Divide and Conquer, Geometry, Sorting, Heap (Priority Queue), Quickselect
- **Language:** Java

---

## Problem Statement

Given an array of `points` where `points[i] = [xi, yi]` represents a point on the **X-Y** plane and an integer `k`, return the `k` closest points to the origin `(0, 0)`.

The distance between two points on the **X-Y** plane is the Euclidean distance (`sqrt((x1 - x2)^2 + (y1 - y2)^2)`).

You may return the answer in **any order**. The answer is guaranteed to be unique (except for the order that it is in).

---

## Core Intuition

- Euclidean distance $\sqrt{x^2 + y^2}$ is strictly increasing for non-negative values, so comparing squared distances $x^2 + y^2$ gives the exact same ordering without needing `Math.sqrt` or floating-point rounding.
- Using a **Min-Heap** (`PriorityQueue<int[]>`) with comparator `(a, b) -> Integer.compare(a[0]*a[0] + a[1]*a[1], b[0]*b[0] + b[1]*b[1])` orders priority in ascending distance so the closest point is always at the top (`peek()` / `poll()`).
- Note that a `PriorityQueue` maintains heap order (root is smallest), not a fully sorted array internally; each `poll()` extracts the next smallest point and restores the heap.
- Insert all points into the Min-Heap, then `poll()` `k` times to collect the `k` closest points.

---

## Dry Run

**Input:** `points = [[3, 3], [5, -1], [-2, 4]]`, `k = 2`

Squared distances ($x^2 + y^2$):
- `[3, 3]` → $3^2 + 3^2 = 18$
- `[5, -1]` → $5^2 + (-1)^2 = 26$
- `[-2, 4]` → $(-2)^2 + 4^2 = 20$

### 1. Insert All Points into Min-Heap (`min`)
1. Offer `[3, 3]` (dist `18`) → top is `[3, 3]` (`18`)
2. Offer `[5, -1]` (dist `26`) → top remains `[3, 3]` (`18`)
3. Offer `[-2, 4]` (dist `20`) → top remains `[3, 3]` (`18`)

### 2. Poll `k = 2` Closest Points
- `i = 0`: `min.poll()` returns `[3, 3]` (dist `18`); next smallest at top becomes `[-2, 4]` (`20`).
- `i = 1`: `min.poll()` returns `[-2, 4]` (dist `20`).

**Output:** `[[3, 3], [-2, 4]]`

---

## Java Implementation

```java
import java.util.PriorityQueue;

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> min = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0] * a[0] + a[1] * a[1], b[0] * b[0] + b[1] * b[1])
        );

        for (int[] point : points) {
            min.offer(point);
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = min.poll();
        }

        return result;
    }
}
```

---

## Complexity Analysis

- **Time Complexity:** $\mathcal{O}(n \log n + k \log n)$, where $n$ is `points.length`. Inserting all $n$ points takes $\mathcal{O}(n \log n)$, and polling `k` elements takes $\mathcal{O}(k \log n)$ (simplifies to $\mathcal{O}(n \log n)$ since $k \le n$).
- **Space Complexity:** $\mathcal{O}(n)$ to store all `n` points in the `PriorityQueue` (excluding the `k x 2` output array).

---

## Edge Cases & Pitfalls

- **Comparator order:** `(a, b) -> Integer.compare(dist(a), dist(b))` puts the smallest distance (closest point) at the top; flipping to `(b, a)` makes it a Max-Heap (largest distance at top).
- **Do not trim size to `k` on a Min-Heap:** Polling from a Min-Heap removes the *closest* point, not the furthest—keep all `n` points before polling `k` times (or use a size-`k` Max-Heap if optimizing space to $\mathcal{O}(k)$).
- **Large coordinates:** If `x` or `y` values are large enough to risk `int` overflow in `x * x + y * y`, use `Long.compare(1L * a[0] * a[0] + 1L * a[1] * a[1], 1L * b[0] * b[0] + 1L * b[1] * b[1])`.
