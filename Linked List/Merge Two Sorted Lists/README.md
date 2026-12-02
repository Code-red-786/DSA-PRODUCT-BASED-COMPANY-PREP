# Merge Two Sorted Lists

A Java solution to merge two sorted singly-linked lists into a single sorted singly-linked list in-place.

## Problem Overview
Given the heads of two sorted linked lists `list1` and `list2`, merge the two lists into one sorted list by splicing together the nodes of the first two lists.

## Approach
This solution uses a **Dummy Head Node** and **Two Pointers** (`list1` and `list2`):

1. Create a `dummy` node (`new ListNode(-1)`) and a `curr` pointer initialized to `dummy`. Having a dummy head avoids edge-case checks for an empty result list.
2. While both `list1` and `list2` are non-null:
   - Compare `list1.val` and `list2.val`.
   - Attach the smaller (or equal) node to `curr.next` and advance that list's pointer.
   - Advance `curr = curr.next`.
3. Once one list reaches `null`, attach the remaining non-null list (`list1` or `list2`) directly to `curr.next` since both input lists are already sorted.
4. Return `dummy.next` as the head of the merged list.

## Complexity Analysis
- **Time Complexity:** $\mathcal{O}(n + m)$, where $n$ and $m$ are the lengths of `list1` and `list2`. Each node is visited once.
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space, as nodes are rearranged in-place without allocating new list nodes for elements.

## Data Structure (`ListNode`)
```java
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
