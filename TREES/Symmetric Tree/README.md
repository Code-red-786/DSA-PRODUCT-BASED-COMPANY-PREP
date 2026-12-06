# 101. Symmetric Tree

**Difficulty:** Easy  
**Topics:** Tree, Depth-First Search (DFS), Breadth-First Search (BFS), Binary Tree  
**Language:** Java

---

## Problem Statement

Given the `root` of a binary tree, check whether it is a **mirror of itself** (i.e., symmetric around its center).

---

## Intuition & Recursion Mindset

A tree is symmetric if its left subtree (`root.left`) and right subtree (`root.right`) are **mirror images** of each other:

1. **Empty Tree:** If `root == null`, return `true`.
2. **Both Null (`t1 == null && t2 == null`):** Mirror positions both end here → return `true`.
3. **Mismatch (`t1 == null || t2 == null || t1.val != t2.val`):** One mirror node is missing or values differ → return `false`.
4. **Mirror Child Pairs:**
   * **Outer pair:** `isMirror(t1.left, t2.right)`
   * **Inner pair:** `isMirror(t1.right, t2.left)`
   * Both must return `true` (`&&`).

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
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode t1, TreeNode t2) {
        if (t1 == null && t2 == null) {
            return true;
        }
        if (t1 == null || t2 == null || t1.val != t2.val) {
            return false;
        }
        return isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left);
    }
}
