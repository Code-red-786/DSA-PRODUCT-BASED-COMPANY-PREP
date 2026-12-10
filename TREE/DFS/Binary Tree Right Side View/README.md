# 199. Binary Tree Right Side View

- **Platform:** LeetCode
- **Difficulty:** Medium
- **Topic:** Binary Tree, Depth-First Search (DFS), Tree Traversal
- **Language:** Java

---

## Problem Statement

Given the `root` of a binary tree, imagine yourself standing on the right side of it, and return the values of the nodes you can see ordered from top to bottom.

---

## Core Intuition

Standing on the right side of a binary tree means seeing the **rightmost node at each depth level** (`0`, `1`, `2`, ...).

Using a **Right-First DFS (`Node -> Right -> Left`)** while tracking `level`:
- Always visit `node.right` before `node.left` so the rightmost nodes at any depth are reached first.
- Use `level == result.size()` to record only the **first node visited at that `level`**. Once a level has been recorded (`level < result.size()`), any later nodes (such as nodes on the left side at the same depth) are ignored.

---

## Dry Run

**Input:** `root = [1, 2, 3, null, 5, null, 4]`

```text
Level 0:          1
                /   \
Level 1:       2     3
                \     \
Level 2:         5     4
```

1. `dfs(1, level = 0)`: `0 == result.size()` (`0 == 0`) → add `1` (`result = [1]`). Go right to `3`.
2. `dfs(3, level = 1)`: `1 == result.size()` (`1 == 1`) → add `3` (`result = [1, 3]`). Go right to `4`.
3. `dfs(4, level = 2)`: `2 == result.size()` (`2 == 2`) → add `4` (`result = [1, 3, 4]`). Children are `null`, unwind to `3`, then `1`.
4. `dfs(2, level = 1)`: `1 == result.size()` (`1 == 3`) is `false` (level `1` already covered by `3`). Go right to `5`.
5. `dfs(5, level = 2)`: `2 == result.size()` (`2 == 3`) is `false` (level `2` already covered by `4`). Unwind.

**Output:** `[1, 3, 4]`

---

## Java Implementation

```java
import java.util.ArrayList;
import java.util.List;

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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        dfs(root, 0, result);
        return result;
    }

    private void dfs(TreeNode node, int level, List<Integer> result) {
        if (node == null) {
            return;
        }

        if (level == result.size()) {
            result.add(node.val);
        }

        dfs(node.right, level + 1, result);
        dfs(node.left, level + 1, result);
    }
}
```

---

## Complexity Analysis

- **Time Complexity:** $\mathcal{O}(n)$, where $n$ is the number of nodes in the binary tree. Each node is visited once.
- **Space Complexity:** $\mathcal{O}(h)$, where $h$ is the height of the tree, due to the recursion call stack ($\mathcal{O}(\log n)$ for a balanced tree and $\mathcal{O}(n)$ for a skewed tree), excluding the output list.

---

## Edge Cases to Keep in Mind

- Empty tree (`root == null`) returns an empty list `[]`.
- Right subtree ends earlier than the left subtree (e.g., `[1, 2, 3, 4, null, null, null, 5]` → `[1, 3, 4, 5]`), where deeper left-side nodes become visible from the right.
- Skewed tree (only left children or only right children).
