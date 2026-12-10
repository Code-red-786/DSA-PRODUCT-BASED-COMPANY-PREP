# 114. Flatten Binary Tree to Linked List

- **Platform:** LeetCode
- **Difficulty:** Medium
- **Topic:** Binary Tree, Linked List, Depth-First Search (DFS), Recursion
- **Language:** Java

---

## Problem Statement

Given the `root` of a binary tree, flatten the tree into a "linked list":
- The "linked list" should use the same `TreeNode` class where the `right` child pointer points to the next node in the list and the `left` child pointer is always `null`.
- The "linked list" should be in the same order as a **pre-order traversal** (`Root -> Left -> Right`) of the binary tree.

---

## Core Intuition

Using a post-order recursion (`flatten(root.left)` then `flatten(root.right)`):
- First flatten both the left and right subtrees so each becomes a right-skewed chain (`left = null`).
- Save references to the original `left` and `right` subtrees.
- Set `root.left = null` and attach the flattened left subtree to `root.right`.
- Walk `curr` to the **tail** of the newly attached left chain (`while (curr.right != null)`) and attach the saved `right` subtree to `curr.right`.

---

## Dry Run

**Input:** `root = [1, 2, 5, 3, 4, null, 6]`

```text
    1
   / \
  2   5
 / \   \
3   4   6
```

1. `flatten(2)`: left `3` and right `4` are leaves. Sets `2.left = null`, `2.right = 3`, walks to `curr = 3`, sets `3.right = 4` → chain `2 -> 3 -> 4`.
2. `flatten(5)`: left is `null`, right is `6`. Sets `5.left = null`, `5.right = null`, `curr = 5`, sets `5.right = 6` → chain `5 -> 6`.
3. `flatten(1)`: saves `left = 2` (`2 -> 3 -> 4`) and `right = 5` (`5 -> 6`). Sets `1.left = null`, `1.right = 2`, walks `curr` from `1` → `2` → `3` → `4` (`curr.right == null`), and sets `4.right = 5`.

**Output:** `1 -> 2 -> 3 -> 4 -> 5 -> 6` (with every `left` pointer `null`).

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
    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }

        flatten(root.left);
        flatten(root.right);

        TreeNode left = root.left;
        TreeNode right = root.right;

        root.left = null;
        root.right = left;

        TreeNode curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }

        curr.right = right;
    }
}
```

---

## Complexity Analysis

- **Time Complexity:** $\mathcal{O}(n^2)$ in the worst case (e.g., a left-skewed tree where finding the tail repeatedly traverses down the right chain), and $\mathcal{O}(n \log n)$ on average for a balanced tree, where $n$ is the number of nodes.
- **Space Complexity:** $\mathcal{O}(h)$, where $h$ is the height of the tree, due to the recursion call stack ($\mathcal{O}(\log n)$ for a balanced tree and $\mathcal{O}(n)$ for a skewed tree).

---

## Edge Cases & Pitfalls

- Empty tree (`root == null`) or single-node tree returns immediately without changes.
- **Tail pointer pitfall:** Always loop `while (curr.right != null)` rather than `while (curr != null)` so `curr` stops on the last valid node instead of becoming `null` and causing a `NullPointerException`.
