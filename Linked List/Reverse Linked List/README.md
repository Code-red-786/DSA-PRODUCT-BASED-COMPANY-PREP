# Reverse Linked List

An iterative Java solution to reverse a singly-linked list in-place using three pointers (`prev`, `curr`, and `next`).

## Problem Overview
Given the `head` of a singly-linked list, reverse the list and return the new head of the reversed list.

## Approach
This solution uses **Iterative Pointer Reversal**:

1. Initialize `prev = null` and `curr = head`.
2. While `curr != null`:
   - Save the next node: `ListNode next = curr.next` (so the rest of the list is not lost).
   - Reverse the current link: `curr.next = prev`.
   - Shift pointers one step forward: `prev = curr` and `curr = next`.
3. When the loop finishes, `curr` is `null` and `prev` points to the new head of the reversed list. Return `prev`.

## Complexity Analysis
- **Time Complexity:** $\mathcal{O}(n)$, where $n$ is the number of nodes in the linked list. Each node is visited once.
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space, since reversal happens in-place with constant extra pointer variables.

## Data Structure (`ListNode`)
```java
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
