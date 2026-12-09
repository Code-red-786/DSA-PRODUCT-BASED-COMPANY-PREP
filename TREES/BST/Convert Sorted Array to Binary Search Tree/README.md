# 108. Convert Sorted Array to Binary Search Tree

**Difficulty:** Easy  
**Topic:** Array, Divide and Conquer, Tree, Binary Search Tree (BST), Binary Tree  
**Language:** Java  

---

## 📌 Problem Statement

Given an integer array `nums` where the elements are sorted in **ascending order**, convert it to a **height-balanced** binary search tree.

> A **height-balanced** binary tree is a binary tree in which the depth of the two subtrees of every node never differs by more than one.

---

## 💡 Intuition & Approach

Because `nums` is already sorted in ascending order, any element chosen as the root automatically guarantees:
- All elements to its **left** are smaller → form the **left subtree**.
- All elements to its **right** are larger → form the **right subtree**.

To keep the resulting BST **height-balanced**, we use a **Divide and Conquer** approach and always pick the **middle element** (`mid = left + (right - left) / 2`) of the current subarray as the root:
1. **Base Case:** If `left > right`, the subarray is empty, so return `null`.
2. **Root Creation:** Pick `nums[mid]` as the current `TreeNode` (using `left + (right - left) / 2` avoids integer overflow).
3. **Recursive Construction:**
   - Recursively build `ok.left` from the left half `[left, mid - 1]`.
   - Recursively build `ok.right` from the right half `[mid + 1, right]`.
4. Return `ok`.

Splitting the array in half at every step ensures the left and right subtrees never differ in height by more than `1`.

---

## 🔍 Dry Run Example

**Input:** `nums = [-10, -3, 0, 5, 9]` (`left = 0, right = 4`)

1. **Initial Call (`[0..4]`):** `mid = 2` → Root = `0`
   - **Left Subarray (`[0..1]`):** `[-10, -3]`
     - `mid = 0` → Node = `-10`
     - Left (`[0..-1]`): `null`
     - Right (`[1..1]`): `mid = 1` → Node = `-3`
   - **Right Subarray (`[3..4]`):** `[5, 9]`
     - `mid = 3` → Node = `5`
     - Left (`[3..2]`): `null`
     - Right (`[4..4]`): `mid = 4` → Node = `9`

**Resulting Height-Balanced BST:**

```text
        0
       / \
     -10  5
       \   \
       -3   9
