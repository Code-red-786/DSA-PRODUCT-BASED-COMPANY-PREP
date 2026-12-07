# 110. Balanced Binary Tree

**Difficulty:** Easy  
**Topics:** Tree, Depth-First Search (DFS), Binary Tree  
**Language:** Java

---

## Problem Statement

Given a binary tree, determine if it is **height-balanced**.

A **height-balanced** binary tree is a binary tree in which the depth of the two subtrees of every node never differs by more than `1` (`|leftHeight - rightHeight| <= 1`).

---

## Intuition

A brute-force approach recomputes subtree heights repeatedly at every node, leading to $\mathcal{O}(n^2)$ time in skewed trees. Instead, we use a **bottom-up (post-order) DFS** that computes height and checks balance in a single pass ($\mathcal{O}(n)$):

* An empty node (`null`) has height `0`.
* At any node, first get `leftHeight` and `rightHeight` from its children.
* If either child returns `-1`, a deeper subtree is already unbalanced—immediately bubble `-1` upward without extra work.
* If `Math.abs(leftHeight - rightHeight) > 1`, this node is unbalanced—return `-1`.
* Otherwise, return `1 + Math.max(leftHeight, rightHeight)` to the parent.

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
    public boolean isBalanced(TreeNode root) {
        return checkHeight(root) != -1;
    }

    private int checkHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = checkHeight(node.left);
        if (leftHeight == -1) {
            return -1;
        }

        int rightHeight = checkHeight(node.right);
        if (rightHeight == -1) {
            return -1;
        }

        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        return 1 + Math.max(leftHeight, rightHeight);
    }
}
