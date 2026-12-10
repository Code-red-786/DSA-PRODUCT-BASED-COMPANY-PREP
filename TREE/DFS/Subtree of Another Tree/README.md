# 572. Subtree of Another Tree

- **Platform:** LeetCode
- **Difficulty:** Easy
- **Topic:** Binary Tree, Depth-First Search (DFS), Tree Traversal
- **Language:** Java

---

## Problem Statement

Given the roots of two binary trees `root` and `subRoot`, return `true` if there is a subtree of `root` with the same structure and node values as `subRoot`, and `false` otherwise.

A subtree of a binary tree `tree` is a tree that consists of a node in `tree` and all of this node's descendants. The tree `tree` could also be considered as a subtree of itself.

---

## Core Intuition

We separate the problem into two clear responsibilities using two recursive functions:

1. **`isSubtree(root, subRoot)` (Search / Traverse):** Walks through candidate nodes in `root`. If `root` is `null`, no match is possible (`false`). Otherwise, it checks whether a matching subtree starts at the current `root` using `same(root, subRoot)`. If not, it continues searching in `root.left` or `root.right`.
2. **`same(a, b)` (Exact Structure & Value Check):** Verifies whether two trees starting at `a` and `b` are identical:
   - If both `a` and `b` are `null` → `true`.
   - If only one of them is `null` or `a.val != b.val` → `false`.
   - Recursively verify both `same(a.left, b.left)` and `same(a.right, b.right)`.

---

## Dry Run

**Input:** `root = [3, 4, 5, 1, 2]`, `subRoot = [4, 1, 2]`

```text
root:          3               subRoot:      4
              / \                           / \
             4   5                         1   2
            / \
           1   2
```

1. Start at `isSubtree(3, 4)`:
   - `same(3, 4)` returns `false` because `3 != 4`.
   - Move to `isSubtree(4, 4)` (left child of `3`).
2. At `isSubtree(4, 4)`:
   - `same(4, 4)` checks `4 == 4`, `1 == 1`, `2 == 2`, and matching `null` children → returns `true`.
3. `isSubtree(4, 4)` returns `true`, so `isSubtree(3, 4)` short-circuits and returns `true` without needing to inspect node `5`.

**Output:** `true`

---

## Java Implementation

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) {
            return false;
        }

        if (same(root, subRoot)) {
            return true;
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean same(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.val != b.val) {
            return false;
        }

        return same(a.left, b.left) && same(a.right, b.right);
    }
}
```

---

## Complexity Analysis

- **Time Complexity:** $\mathcal{O}(m \times n)$, where $m$ is the number of nodes in `root` and $n$ is the number of nodes in `subRoot`. In the worst case, `same` can take up to $\mathcal{O}(n)$ time at each of the $m$ nodes in `root`.
- **Space Complexity:** $\mathcal{O}(h)$, where $h$ is the height of `root`, representing the maximum recursion call stack depth ($\mathcal{O}(\log m)$ for a balanced tree and $\mathcal{O}(m)$ for a skewed tree).

---

## Edge Cases to Keep in Mind

- `subRoot` matches at the main `root` itself.
- `subRoot` is deeper inside `root` (requires recursive `isSubtree` calls on left/right children rather than calling `same` only on direct children).
- Same node values exist, but tree shapes differ (for example, left child vs. right child placement).
