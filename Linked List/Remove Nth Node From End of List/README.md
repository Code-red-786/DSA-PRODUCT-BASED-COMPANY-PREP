# Remove Nth Node From End of List

**Difficulty:** Medium  
**Approach:** Two Pointers + Dummy Node (One Pass)

## Problem Statement

Given the `head` of a linked list, remove the `n`th node from the end of the list and return its head.

### Examples

* **Example 1:**
  * **Input:** `head = [1, 2, 3, 4, 5]`, `n = 2`
  * **Output:** `[1, 2, 3, 5]`
  * **Explanation:** The 2nd node from the end is `4`. Removing it gives `[1, 2, 3, 5]`.

* **Example 2:**
  * **Input:** `head = [1]`, `n = 1`
  * **Output:** `[]`

---

## Intuition

1. **Why a `dummy` node?**  
   If we have to remove the `head` node itself (for example, `head = [1, 2, 3]` and `n = 3`), there is no node before `head`. Attaching a `dummy` node before `head` (`dummy.next = head`) gives us a safe anchor so the same deletion logic works for every case, including head removal and single-node lists.

2. **Why `fast` moves `n + 1` steps ahead?**  
   To delete a node in a singly linked list, we need a pointer sitting **one step before** the target node. Moving `fast` `n + 1` steps ahead creates a gap of `n` nodes between `slow` and `fast`. When both move one step at a time until `fast == null`, `slow` lands right before the node to remove.

3. **Skipping the node (`slow.next = slow.next.next`)**  
   Instead of freeing memory manually, we bypass the target node by pointing `slow.next` directly to `slow.next.next`.

---

## Java Solution

```java
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = dummy;

        // Move fast n + 1 steps ahead so slow stops right before the target node
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // Move both pointers together until fast reaches null
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Skip the nth node from the end
        slow.next = slow.next.next;

        return dummy.next;
    }
}
