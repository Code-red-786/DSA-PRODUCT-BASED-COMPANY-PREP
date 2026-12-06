# 100. Same Tree

**Difficulty:** Easy  
**Topics:** Tree, Depth-First Search (DFS), Breadth-First Search (BFS), Binary Tree  
**Language:** Java

---

## Problem Statement

Given the roots of two binary trees `p` and `q`, write a function to check if they are the **same** or not.

Two binary trees are considered the same if they are **structurally identical**, and the nodes have the **same value**.

---

## Intuition & Recursion Mindset

We solve this using **simultaneous Depth-First Search (DFS)** recursion across both trees `p` and `q`:

1. **Both Null (`p == null && q == null`):** Both branches ended together, so they match structurally → return `true`.
2. **Mismatch (`p == null || q == null || p.val != q.val`):** One side is `null` while the other isn't, or node values differ → return `false`.
3. **Recurse on Same-Side Children:** Verify that both left subtrees match (`isSameTree(p.left, q.left)`) **and** both right subtrees match (`isSameTree(p.right, q.right)`). Because `&&` short-circuits, the first `false` stops further calls on that branch.

---

## Java Solution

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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null || p.val != q.val) {
            return false;
        }
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
