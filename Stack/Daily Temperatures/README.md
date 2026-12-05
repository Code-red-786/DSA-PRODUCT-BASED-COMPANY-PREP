# 739. Daily Temperatures

- **Difficulty:** Medium
- **Pattern:** Monotonic Stack (`ArrayDeque`)
- **Language:** Java

---

## Problem Summary

Given an array `temperatures` representing daily temperatures, return an array `answer` such that `answer[i]` is the number of days you have to wait after day `i` to get a warmer temperature. If there is no future day for which this is possible, set `answer[i] = 0`.

---

## Intuition & Approach

Instead of scanning forward for each day in `O(n^2)` time, maintain a **monotonically decreasing stack of indices** (`Deque<Integer> stack = new ArrayDeque<>()`).

- Store **indices** rather than values so we can compute the day gap as `i - prevIndex`.
- For each day `i`, while the stack is not empty and `temperatures[i] > temperatures[stack.peek()]`:
  - Pop `prevIndex` from the stack.
  - Set `answer[prevIndex] = i - prevIndex`.
- Push current index `i` onto the stack.
- Any indices left in the stack at the end have no warmer future day and remain `0`.

---

## Dry Run

Input: `temperatures = [73, 74, 75, 71, 69, 72, 76, 73]`

| Day `i` | Temp | Stack (indices, top at right) | Updates to `answer` |
| :---: | :---: | :--- | :--- |
| `0` | `73` | `[0]` | — |
| `1` | `74` | `[1]` | `74 > 73` -> pop `0`, `answer[0] = 1 - 0 = 1` |
| `2` | `75` | `[2]` | `75 > 74` -> pop `1`, `answer[1] = 2 - 1 = 1` |
| `3` | `71` | `[2, 3]` | `71 <= 75` -> push `3` |
| `4` | `69` | `[2, 3, 4]` | `69 <= 71` -> push `4` |
| `5` | `72` | `[2, 5]` | `72 > 69` -> pop `4` (`answer[4] = 1`); `72 > 71` -> pop `3` (`answer[3] = 2`) |
| `6` | `76` | `[6]` | `76 > 72` -> pop `5` (`answer[5] = 1`); `76 > 75` -> pop `2` (`answer[2] = 4`) |
| `7` | `73` | `[6, 7]` | `73 <= 76` -> push `7` |

Output: `[1, 1, 4, 2, 1, 1, 0, 0]`

---

## Java Solution

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                answer[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }

        return answer;
    }
}
