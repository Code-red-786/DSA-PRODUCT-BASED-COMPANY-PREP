# 215. Kth Largest Element in an Array

- **Platform:** LeetCode
- **Difficulty:** Medium
- **Topic:** Array, Divide and Conquer, Sorting, Heap (Priority Queue), Quickselect
- **Language:** Java

---

## Problem Statement

Given an integer array `nums` and an integer `k`, return the `k`-th largest element in the array.

Note that it is the `k`-th largest element in the sorted order, not the `k`-th distinct element. Can you solve it without sorting?

---

## Core Intuition

- In Java, `new PriorityQueue<>()` defaults to a **Min-Heap** (`smallest` element at the top).
- If we maintain a Min-Heap of size at most `k` across all elements in `nums`:
  - Whenever the heap size exceeds `k` (`minHeap.size() > k`), we remove the smallest element using `minHeap.poll()`.
  - After processing the entire array, the heap holds the `k` largest elements in `nums`, and the root (`minHeap.peek()`) is the smallest among those `k` elements—which is exact the **`k`-th largest** element.

---

## Dry Run

**Input:** `nums = [3, 2, 1, 5, 6, 4]`, `k = 2`

1. `num = 3`: heap `[3]` (size `1`)
2. `num = 2`: heap `[2, 3]` (size `2`)
3. `num = 1`: offer `1` → `[1, 2, 3]` (size `3 > 2`) → `poll()` removes `1` → heap `[2, 3]`
4. `num = 5`: offer `5` → `[2, 3, 5]` (size `3 > 2`) → `poll()` removes `2` → heap `[3, 5]`
5. `num = 6`: offer `6` → `[3, 5, 6]` (size `3 > 2`) → `poll()` removes `3` → heap `[5, 6]`
6. `num = 4`: offer `4` → `[4, 5, 6]` (size `3 > 2`) → `poll()` removes `4` → heap `[5, 6]`

**Output:** `minHeap.peek()` → `5`

---

## Java Implementation

```java
import java.util.PriorityQueue;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num); // equivalent to minHeap.add(num)
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
}
```

---

## Complexity Analysis

- **Time Complexity:** $\mathcal{O}(n \log k)$, where $n$ is the length of `nums`. Each of the $n$ elements performs heap insertion and (at most) removal on a heap of size at most $k$, taking $\mathcal{O}(\log k)$ per operation.
- **Space Complexity:** $\mathcal{O}(k)$ to store at most `k` elements in the `PriorityQueue`.

---

## Edge Cases & Pitfalls

- **Do not break early at `size == k`:** All elements in `nums` must be evaluated so larger elements arriving later can enter the heap and push out smaller ones.
- **Check `size() > k` (not `size() == k`):** Push first, then evict the smallest element only when the heap exceeds size `k`.
- **Duplicates are included naturally:** Since the problem asks for the `k`-th largest element in sorted order rather than distinct order, duplicate values behave as expected.
