# Intersection of Two Linked Lists

**Difficulty:** Easy  
**Approaches:** `HashSet` (`O(m + n)` time, `O(m)` space) / Two Pointers Switching (`O(m + n)` time, `O(1)` space)

## Problem Statement

Given the heads of two singly linked-lists `headA` and `headB`, return the node at which the two lists intersect. If the two linked lists have no intersection at all, return `null`. The lists must retain their original structure after the function returns.

### Examples

* **Example 1:**
  * **Input:** `listA = [4, 1, 8, 4, 5]`, `listB = [5, 6, 1, 8, 4, 5]` (intersecting at node `8`)
  * **Output:** Node with value `8`

* **Example 2:**
  * **Input:** `listA = [2, 6, 4]`, `listB = [1, 5]`
  * **Output:** `null`

---

## Intuition

1. **Node reference (`==`), not just value (`val`):**  
   Two nodes with the same value (such as the two `1`s in Example 1) are not an intersection unless they point to the **same object in memory** (`a == b`).

2. **Two Pointers Switching (`O(1)` space):**  
   `listA` and `listB` can have different lengths before meeting. By starting `a` at `headA` and `b` at `headB`, and sending each pointer to the other list's head when it hits `null`:
   * Both travel `lengthA + lengthB` total steps.
   * If they intersect, they meet at the exact shared node (`a == b`).
   * If they do not intersect, both hit `null` together and return `null`.

---

## Java Solution (Optimal `O(1)` Space)

```java
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }

        ListNode a = headA;
        ListNode b = headB;

        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }

        return a;
    }
}
