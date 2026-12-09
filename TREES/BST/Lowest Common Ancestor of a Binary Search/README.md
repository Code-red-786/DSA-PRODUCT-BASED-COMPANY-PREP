# 235. Lowest Common Ancestor of a Binary Search Tree

**Difficulty:** Medium  
**Topic:** Tree, Depth-First Search, Binary Search Tree (BST), Binary Tree  
**Language:** Java  

---

## 📌 Problem Statement

Given a binary search tree (BST), find the **lowest common ancestor (LCA)** node of two given nodes `p` and `q` in the BST.

> According to the definition of LCA on Wikipedia: *"The lowest common ancestor is defined between two nodes `p` and `q` as the lowest node in `T` that has both `p` and `q` as descendants (where we allow a node to be a descendant of itself)."*

---

## 💡 Intuition & Approach

In a **Binary Search Tree (BST)**:
- All nodes in the **left subtree** have values strictly **less** than the current node (`node.val`).
- All nodes in the **right subtree** have values strictly **greater** than the current node (`node.val`).

Starting from `curr = root`, there are only three possibilities at any node:
1. **Both `p` and `q` are smaller than `curr` (`p.val < curr.val && q.val < curr.val`):**  
   Both target nodes lie in the left subtree, so move left (`curr = curr.left`).
2. **Both `p` and `q` are greater than `curr` (`p.val > curr.val && q.val > curr.val`):**  
   Both target nodes lie in the right subtree, so move right (`curr = curr.right`).
3. **Split Point (or one node equals `curr`):**  
   Either `p` and `q` branch into different subtrees, or `curr` itself is equal to `p` or `q`. This node is the exact **Lowest Common Ancestor**, so return `curr`.

Using an iterative `while` loop avoids recursion stack overhead and achieves **$O(1)$ auxiliary space**.

---

## 🔍 Dry Run Example

**Input BST:** `[6, 2, 8, 0, 4, 7, 9, null, null, 3, 5]`, `p = 2`, `q = 4`

```text
        6
       / \
      2   8
     / \ / \
    0  4 7  9
      / \
     3   5
