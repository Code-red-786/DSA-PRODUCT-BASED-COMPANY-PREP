
# 98. Validate Binary Search Tree

**Difficulty:** Medium  
**Topic:** Binary Tree, BST, Recursion, DFS  
**Language:** Java

## Problem Statement

Given the root of a binary tree, determine whether it is a valid Binary Search Tree (BST).

A valid BST satisfies the following conditions:

- All nodes in the left subtree contain values strictly smaller than the current node.
- All nodes in the right subtree contain values strictly greater than the current node.
- Both left and right subtrees must also be valid BSTs.

## Approach: Recursion with Minimum and Maximum Range

We use recursion to validate every node within an allowed range.

1. Initially, assign the range `Long.MIN_VALUE` to `Long.MAX_VALUE`.
2. If the current node is null, return true.
3. Check whether the current node's value is within the allowed range.
4. For the left subtree, update the maximum value to the current node's value.
5. For the right subtree, update the minimum value to the current node's value.
6. If both subtrees are valid, return true.

## Java Solution

```java
class Solution {
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean validate(TreeNode root, long min, long max) {

        if (root == null) {
            return true;
        }

        if (root.val <= min || root.val >= max) {
            return false;
        }

        return validate(root.left, min, root.val) &&
               validate(root.right, root.val, max);
    }
}
```

## Example

**Input:**
```text
root = [10,5,15,null,null,6,20]
```

**Output:**
```text
false
```

**Explanation:**

Node 6 is in the right subtree of node 10, but its value is smaller than 10. Therefore, it violates the BST property.

## Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time | O(N) | Every node is visited once. |
| Space | O(H) | Recursion stack depends on tree height. |

Where:
- N = Number of nodes
- H = Height of the tree

## Key Learnings

- Understanding BST properties.
- Recursion and DFS traversal.
- Maintaining minimum and maximum boundaries.
- Validating the entire subtree, not just immediate children.
- Using `long` to handle integer boundary edge cases.

## Important Note

A BST does not allow duplicate values.

Using `Long.MIN_VALUE` and `Long.MAX_VALUE` ensures that even `Integer.MIN_VALUE` and `Integer.MAX_VALUE` can be valid node values.

---

**LeetCode Problem:** [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/)

**Status:** Solved ✅
```
