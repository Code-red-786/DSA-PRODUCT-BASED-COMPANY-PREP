# 543. Diameter of Binary Tree

**Difficulty:** Easy  
**Topics:** Tree, Depth-First Search (DFS), Binary Tree  
**Language:** Java

---

## Problem Statement

Given the `root` of a binary tree, return the length of the **diameter** of the tree.

The **diameter** of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the `root`.

The length of a path between two nodes is represented by the number of **edges** between them.

---

## Intuition

At any node `u`, the longest path that turns at `u` connects the deepest node in its left subtree to the deepest node in its right subtree, which has length `leftHeight + rightHeight` (in edges).

Instead of calling a separate height function at every node ($\mathcal{O}(n^2)$), we compute subtree heights **bottom-up (post-order)** in a single pass ($\mathcal{O}(n)$):

* An empty node (`null`) returns height `0`.
* At each node, recursively get `leftH` and `rightH` from its children.
* Update `maxDiameter = Math.max(maxDiameter, leftH + rightH)`.
* Return `1 + Math.max(leftH, rightH)` upward so the parent knows how many edges reach its deepest descendant along that branch.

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
    private int maxDiameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return maxDiameter;
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftH = height(node.left);
        int rightH = height(node.right);

        maxDiameter = Math.max(maxDiameter, leftH + rightH);

        return 1 + Math.max(leftH, rightH);
    }
}
