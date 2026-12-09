# 230. Kth Smallest Element in a BST

**Difficulty:** Medium  
**Topic:** Tree, Depth-First Search, Binary Search Tree (BST), Binary Tree  
**Language:** Java  

---

## 📌 Problem Statement

Given the `root` of a binary search tree, and an integer `k`, return the `kth` smallest value (**1-indexed**) of all the values of the nodes in the tree.

---

## 💡 Intuition & Approach

A fundamental property of a **Binary Search Tree (BST)** is that an **Inorder Traversal (`Left → Root → Right`)** visits all nodes in **strictly ascending (sorted) order**.

Instead of storing the entire inorder traversal in a separate list ($O(N)$ extra space), we can track visited nodes on the fly using two instance variables:
- `count`: Counts how many nodes have been visited so far in sorted order.
- `ans`: Stores the value of the `kth` node once `count == k`.

### Early Pruning Optimization
- As soon as `count == k`, we record `ans = root.val` and return immediately.
- Adding `count > k` in the base case (`if (root == null || count > k) return;`) prevents unnecessary recursive calls into the remaining right subtrees once the answer is already found.

---

## 🔍 Dry Run Example

**Input BST:** `[5, 3, 6, 2, 4, null, null, 1]`, `k = 3`

```text
        5
       / \
      3   6
     / \
    2   4
   /
  1
