# 112. Path Sum

**Difficulty:** Easy  
**Topics:** Tree, Depth-First Search (DFS), Breadth-First Search (BFS), Binary Tree  
**Language:** Java

---

## Problem Statement

Given the `root` of a binary tree and an integer `targetSum`, return `true` if the tree has a **root-to-leaf** path such that adding up all the values along the path equals `targetSum`.

A **leaf** is a node with no children (`left == null && right == null`).

---

## Intuition & Recursion Mindset

We use top-down **Depth-First Search (DFS)** and subtract each visited node's value from `targetSum` as we move down toward the leaves:

1. **Null Node (`root == null`):** Empty tree or dead end past a single child → no valid root-to-leaf path exists here, so return `false`.
2. **Leaf Node (`root.left == null && root.right == null`):** The path ends at this node, so check directly whether the remaining sum equals the leaf value (`targetSum == root.val`). Do not recurse further.
3. **Internal Node:** Subtract `root.val` (`remaining = targetSum - root.val`) and check if either the left subtree or right subtree has a valid path (`hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining)`). Because `||` short-circuits, finding one valid leaf path immediately bubbles `true` up.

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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }

        if (root.left == null && root.right == null) {
            return targetSum == root.val;
        }

        int remaining = targetSum - root.val;
        return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
    }
}
