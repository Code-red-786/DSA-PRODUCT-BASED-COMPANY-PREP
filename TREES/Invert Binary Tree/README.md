# 226. Invert Binary Tree

**Difficulty:** Easy  
**Topics:** Tree, Depth-First Search (DFS), Breadth-First Search (BFS), Binary Tree  
**Language:** Java

---

## Problem Statement

Given the `root` of a binary tree, invert the tree, and return its `root`.

Inverting a binary tree swaps the `left` and `right` children of every node in the tree, producing its mirror image.

---

## Intuition & Recursion Mindset

We solve this using **Depth-First Search (DFS)** recursion by swapping child pointers at each node and recursing down both subtrees:

1. **Base Case:** If `root == null`, return `null`.
2. **Swap Pointers:** Store `root.left` in `temp`, set `root.left = root.right`, and set `root.right = temp`.
3. **Recurse on Subtrees:** Call `invertTree(root.left)` and `invertTree(root.right)` so every subtree is inverted.
4. **Return Root:** Return `root` back to the caller.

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
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}
