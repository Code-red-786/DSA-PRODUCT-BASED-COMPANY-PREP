# 105. Construct Binary Tree from Preorder and Inorder Traversal

- **Platform:** LeetCode
- **Difficulty:** Medium
- **Topic:** Binary Tree, Array, Divide and Conquer, Recursion, Tree Traversal
- **Language:** Java

---

## Problem Statement

Given two integer arrays `preorder` and `inorder` where `preorder` is the preorder traversal of a binary tree and `inorder` is the inorder traversal of the same tree, construct and return the binary tree.

---

## Core Intuition

- **`preorder` (`Root -> Left -> Right`)** gives the next node value (`p` pointer) to construct.
- **`inorder` (`Left -> Root -> Right`)** tracks completed subtrees (`i` pointer) from left to right.
- Using a **`stop` boundary** avoids a `HashMap` and extra index range variables:
  - When recursing into the **left child**, pass `stop = node.val`. In inorder traversal, the current `node.val` appears right after its left subtree finishes, so `inorder[i] == stop` signals that the left subtree is done.
  - When recursing into the **right child**, pass the parent's `stop`. Once the right subtree finishes, recursion should only stop when `inorder[i]` reaches that ancestor boundary.

---

## Dry Run

**Input:** `preorder = [3, 9, 20, 15, 7]`, `inorder = [9, 3, 15, 20, 7]`

Initial state: `p = 0`, `i = 0` (`inorder[0] = 9`), `stop = Integer.MIN_VALUE`.

1. `build(stop = MIN_VALUE)`: `preorder[0] = 3` → create `3` (`p = 1`). Recurse left with `stop = 3`.
2. `build(stop = 3)`: `preorder[1] = 9` → create `9` (`p = 2`). Recurse left with `stop = 9`.
3. `build(stop = 9)`: `inorder[0] == 9` (`stop` hit) → `i = 1`, return `null` (`9.left = null`). Recurse right with `stop = 3`.
4. `build(stop = 3)` (right of `9`): `inorder[1] == 3` (`stop` hit) → `i = 2`, return `null` (`9.right = null`). `9` returns to `3.left`.
5. Back at `3`, recurse right with `stop = MIN_VALUE`:
   - `preorder[2] = 20` → create `20` (`p = 3`).
   - Left (`stop = 20`): `preorder[3] = 15` (`p = 4`), left (`stop = 15`) hits `inorder[2] == 15` (`i = 3`, `null`), right (`stop = 20`) hits `inorder[3] == 20` (`i = 4`, `null`) → `20.left = 15`.
   - Right (`stop = MIN_VALUE`): `preorder[4] = 7` (`p = 5`), left (`stop = 7`) hits `inorder[4] == 7` (`i = 5`, `null`), right (`stop = MIN_VALUE`) hits `p >= 5` (`null`) → `20.right = 7`.
6. `20` returns to `3.right`, and `3` returns as the root.

```text
    3
   / \
  9  20
     / \
    15  7
```

**Output:** `[3, 9, 20, null, null, 15, 7]`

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
    int i = 0, p = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return build(preorder, inorder, Integer.MIN_VALUE);
    }

    private TreeNode build(int[] preorder, int[] inorder, int stop) {
        if (p >= preorder.length) {
            return null;
        }
        if (inorder[i] == stop) {
            i++;
            return null;
        }

        TreeNode node = new TreeNode(preorder[p++]);
        node.left = build(preorder, inorder, node.val);
        node.right = build(preorder, inorder, stop);
        return node;
    }
}
```

---

## Complexity Analysis

- **Time Complexity:** $\mathcal{O}(n)$, where $n$ is the number of nodes in the tree. Both `p` and `i` advance at most $n$ times across the entire recursion.
- **Space Complexity:** $\mathcal{O}(h)$, where $h$ is the height of the tree, used by the recursion call stack ($\mathcal{O}(\log n)$ for a balanced tree and $\mathcal{O}(n)$ for a skewed tree), with no extra hash map.

---

## Edge Cases & Caveats

- Single-node tree (`preorder = [1]`, `inorder = [1]`) returns root `1`.
- Skewed trees (left-skewed or right-skewed) are handled naturally via `inorder[i] == stop` and `p >= preorder.length`.
- Sentinel caveat: `Integer.MIN_VALUE` assumes no tree node has value `Integer.MIN_VALUE`.
