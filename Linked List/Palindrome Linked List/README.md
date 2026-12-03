# Palindrome Linked List

**Difficulty:** Easy  
**Approaches:** `ArrayList` Two Pointers (`O(n)` space) / Middle + Reverse Second Half (`O(1)` space)

## Problem Statement

Given the `head` of a singly linked list, return `true` if it is a palindrome or `false` otherwise.

### Examples

* **Example 1:**
  * **Input:** `head = [1, 2, 2, 1]`
  * **Output:** `true`

* **Example 2:**
  * **Input:** `head = [1, 2]`
  * **Output:** `false`

---

## Approaches

### 1. Easy & Straightforward: Copy to `ArrayList` + Two Pointers

1. Traverse the linked list and store all node values in an `ArrayList<Integer>`.
2. Use two pointers `left = 0` and `right = list.size() - 1` and compare elements moving inward.
3. If any pair does not match, return `false`; otherwise return `true`.

```java
import java.util.ArrayList;
import java.util.List;

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

class Solution {
    public boolean isPalindrome(ListNode head) {
        List<Integer> list = new ArrayList<>();

        ListNode curr = head;
        while (curr != null) {
            list.add(curr.val);
            curr = curr.next;
        }

        int left = 0;
        int right = list.size() - 1;
        while (left < right) {
            if (!list.get(left).equals(list.get(right))) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
