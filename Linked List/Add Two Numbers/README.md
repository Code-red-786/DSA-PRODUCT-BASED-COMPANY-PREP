# Add Two Numbers

**Difficulty:** Medium  
**Approach:** Dummy Head + Digit-by-Digit Addition with Carry (`O(max(m, n))` time & space)

## Problem Statement

Given two non-empty linked lists `l1` and `l2` representing two non-negative integers with digits stored in **reverse order** (one digit per node), add the two numbers and return the sum as a linked list. You may assume there are no leading zeros except for the number `0` itself.

### Examples

* **Example 1:**
  * **Input:** `l1 = [2, 4, 3]`, `l2 = [5, 6, 4]` (`342 + 465 = 807`)
  * **Output:** `[7, 0, 8]`

* **Example 2:**
  * **Input:** `l1 = [0]`, `l2 = [0]`
  * **Output:** `[0]`

* **Example 3:**
  * **Input:** `l1 = [9, 9, 9, 9, 9, 9, 9]`, `l2 = [9, 9, 9, 9]`
  * **Output:** `[8, 9, 9, 9, 0, 0, 0, 1]`

---

## Intuition

1. **Reverse order helps left-to-right addition:**  
   Because digits start from the ones place at the head, we add corresponding digits and carry forward in a single pass.

2. **Carry calculation:**  
   Start each step with `sum = carry`. Add `l1.val` and `l2.val` if those nodes are non-null, then advance those pointers. The new digit is `sum % 10`, and the next carry is `sum / 10`.

3. **Looping until everything finishes:**  
   Condition `l1 != null || l2 != null || carry != 0` ensures unequal lengths and a final leftover `carry = 1` are both handled cleanly.

4. **Dummy node for clean list building:**  
   Attach each new node to `curr.next`, move `curr = curr.next`, and return `dummy.next` to skip the placeholder `0` node.

---

## Java Solution

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;
        }

        return dummy.next;
    }
}
