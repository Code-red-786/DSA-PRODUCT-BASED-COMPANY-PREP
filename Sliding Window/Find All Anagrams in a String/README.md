438. Find All Anagrams in a String

Difficulty: Medium
Topics: Sliding Window, String, Hash Table, Frequency Array

Problem Statement

You are given two strings s and p.

Return an array of all starting indices of p's anagrams in s.

An anagram is a word formed by rearranging the characters of another word. Both strings must contain the same characters with the same frequencies.

The answer can be returned in any order.

Example 1

Input:

text
s = "cbaebabacd"
p = "abc"


Output:

text
[0,6]


Explanation:

Substring "cba" starting at index 0 is an anagram of "abc".
Substring "bac" starting at index 6 is an anagram of "abc".
Example 2

Input:

text
s = "abab"
p = "ab"


Output:

text
[0,1,2]


Explanation:

The substrings "ab", "ba", and "ab" are all anagrams of "ab".

Approach: Fixed Size Sliding Window + Frequency Array

We use a fixed-size sliding window because every possible anagram must have the same length as p.

Algorithm
Create two frequency arrays of size 26.
Store the character frequencies of string p in freqp.
Initialize the left pointer to 0.
Traverse string s using the right pointer.
Add the current character to the window frequency array.
If the window size exceeds p.length(), remove the leftmost character and move the left pointer.
When the window size equals p.length(), compare both frequency arrays.
If both arrays are equal, add the starting index left to the result.
Return the result list.
Java Solution
java
import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> res = new ArrayList<>();

        // If p is longer than s, no anagram is possible
        if (s.length() < p.length()) {
            return res;
        }

        // Frequency arrays for s and p
        int freqs[] = new int[26];
        int freqp[] = new int[26];

        // Store frequency of characters in p
        for (int i = 0; i < p.length(); i++) {
            freqp[p.charAt(i) - 'a']++;
        }

        int left = 0;

        // Sliding window traversal
        for (int right = 0; right < s.length(); right++) {

            // Add current character to window
            freqs[s.charAt(right) - 'a']++;

            // Shrink window if size exceeds p.length()
            if (right - left + 1 > p.length()) {

                // Remove leftmost character
                freqs[s.charAt(left) - 'a']--;

                // Move left pointer
                left++;
            }

            // Check if window size equals p.length()
            if (right - left + 1 == p.length()) {

                // Compare both frequency arrays
                if (Arrays.equals(freqs, freqp)) {
                    res.add(left);
                }
            }
        }

        return res;
    }
}

Important Code Logic
1. Store pattern frequency
java
freqp[p.charAt(i) - 'a']++;


Counts the frequency of each character in string p.

2. Add character to window
java
freqs[s.charAt(right) - 'a']++;


Adds the current character to the sliding window.

3. Remove leftmost character
java
freqs[s.charAt(left) - 'a']--;
left++;


Removes the character that goes outside the window.

4. Check fixed window size
java
right - left + 1 == p.length()


Ensures that the current window has the same length as p.

5. Compare frequencies
java
Arrays.equals(freqs, freqp)


If both frequency arrays are equal, the current substring is an anagram.

6. Store starting index
java
res.add(left);


Adds the starting index of the matching substring.

Complexity Analysis
Time Complexity: O(26 × n) = O(n), because comparing two fixed-size frequency arrays takes constant time.
Space Complexity: O(26) = O(1), because we use two fixed-size arrays.
Key Learnings
Fixed Size Sliding Window.
Two Pointers technique.
Character frequency counting.
Anagram detection using frequency arrays.
Comparing character frequencies instead of sorting strings.
Conclusion

This problem can be efficiently solved using Fixed Size Sliding Window and Frequency Arrays.

Time Complexity: O(n)
Space Complexity: O(1)

Important Pattern: When finding anagrams of a string, use a fixed-size sliding window equal to the pattern length.
