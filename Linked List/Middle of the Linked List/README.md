# Middle of the Linked List

A Java solution to find the middle node of a singly-linked list in a single pass using the Slow and Fast Pointer (Tortoise and Hare) technique.

## Problem Overview
Given the `head` of a singly-linked list, return the middle node of the linked list. If there are two middle nodes, return the **second middle node**.

## Approach
This solution uses **Two Pointers (`slow` and `fast`)**:

1. Initialize both `slow` and `fast` pointers to `head`.
2. Traverse the list while `fast != null` and `fast.next != null`:
   - Move `slow` forward by **1 step** (`slow = slow.next`).
   - Move `fast` forward by **2 steps** (`fast = fast.next.next`).
3. When the loop stops, `fast` has reached the end (or one step before the end), so `slow` points to the middle node (the second middle node when the length is even).
4. Return `slow`.

## Complexity Analysis
- **Time Complexity:** $\mathcal{O}(n)$, where $n$ is the number of nodes in the linked list. `fast` traverses the list once in linear time.
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space, using only two pointers without extra memory.

## Data Structure (`ListNode`)
```java
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
