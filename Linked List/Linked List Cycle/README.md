# Linked List Cycle

A Java solution to detect whether a singly-linked list contains a cycle using Floyd's Tortoise and Hare (Slow and Fast Pointer) algorithm.

## Problem Overview
Given `head`, the head of a linked list, determine if the linked list has a cycle in it. A cycle exists if there is some node in the list that can be reached again by continuously following the `next` pointer.

## Approach
This solution uses **Two Pointers (`slow` and `fast`)**:

1. Initialize both `slow` and `fast` pointers to `head`.
2. Traverse the list while `fast != null` and `fast.next != null`:
   - Move `slow` forward by **1 step** (`slow = slow.next`).
   - Move `fast` forward by **2 steps** (`fast = fast.next.next`).
   - If `slow == fast`, the two pointers have met inside a cycle, so return `true`.
3. If `fast` or `fast.next` reaches `null`, the list ends without a cycle, so return `false`.

## Complexity Analysis
- **Time Complexity:** $\mathcal{O}(n)$, where $n$ is the number of nodes in the linked list. If there is no cycle, `fast` reaches the end in linear time; if there is a cycle, both pointers meet in linear time.
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space, using only two pointer variables without extra data structures.

## Data Structure (`ListNode`)
```java
class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}
