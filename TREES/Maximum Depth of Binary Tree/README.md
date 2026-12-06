# 104. Maximum Depth of Binary Tree

**Difficulty:** Easy  
**Topics:** Tree, Depth-First Search (DFS), Breadth-First Search (BFS), Binary Tree  
**Language:** Java

---

## Problem Statement

Given the `root` of a binary tree, return its **maximum depth**.

A binary tree's **maximum depth** is the number of nodes along the longest path from the `root` node down to the farthest leaf node.

---

## Intuition & Recursion Mindset

We solve this using **post-order Depth-First Search (DFS)** recursion by breaking the problem down at each node:

1. **Base Case:** If `root == null`, there are no nodes in this subtree, so depth is `0`.
2. **Subtree Calls:** Recursively compute the maximum depth of the left subtree (`leftDepth`) and the right subtree (`rightDepth`).
3. **Combine at Current Node:** Take the larger of the two subtree depths and add `1` for the current node: `1 + Math.max(leftDepth, rightDepth)`.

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
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        return 1 + Math.max(leftDepth, rightDepth);
    }
}
