# 102. Binary Tree Level Order Traversal

**Difficulty:** Medium  
**Topics:** Tree, Breadth-First Search (BFS), Depth-First Search (DFS), Binary Tree  
**Language:** Java

---

## Problem Statement

Given the `root` of a binary tree, return the **level order traversal** of its nodes' values (that is, from left to right, level by level).

---

## Approaches

### 1. Breadth-First Search (Iterative Queue)

We use a FIFO `Queue<TreeNode>` to process nodes level by level:

1. Return an empty list immediately if `root == null`.
2. Push `root` into the queue.
3. In each `while (!queue.isEmpty())` iteration:
   * Capture `int levelSize = queue.size()` **before** polling so inner loop additions do not alter the current level's count.
   * Create `currentLevel` list and poll `levelSize` nodes, recording `curr.val` and enqueueing non-null `curr.left` and `curr.right` children.
   * Append `currentLevel` to `result` after the `for` loop finishes.

### 2. Depth-First Search (Recursive Pre-Order with Level Tracking)

We traverse depth-first while passing the current `level` (`0`-indexed) down the call stack:

1. Base case: return if `node == null`.
2. If `result.size() == level`, we have reached this depth for the first time—append a new `ArrayList<>()` to `result`.
3. Add `node.val` to `result.get(level)`.
4. Recurse on `node.left` with `level + 1`, then `node.right` with `level + 1` so left-to-right order is preserved within each level.

---

## Java Solutions

### Approach 1: BFS (Queue)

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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode curr = queue.poll();
                currentLevel.add(curr.val);

                if (curr.left != null) {
                    queue.offer(curr.left);
                }
                if (curr.right != null) {
                    queue.offer(curr.right);
                }
            }

            result.add(currentLevel);
        }

        return result;
    }
}
