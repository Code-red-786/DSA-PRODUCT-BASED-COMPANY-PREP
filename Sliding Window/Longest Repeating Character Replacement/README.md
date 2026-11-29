424. Longest Repeating Character Replacement

Difficulty: Medium
Topic: Sliding Window, Two Pointers, String, Frequency Array

Problem Statement

You are given a string s consisting of uppercase English letters and an integer k.

You can choose any character and change it to any other uppercase English character at most k times.

Return the length of the longest substring containing the same letter after performing at most k replacements.

Example 1

Input:

text
s = "ABAB", k = 2


Output:

text
4


Explanation:

Replace both A characters with B to get "BBBB".

Example 2

Input:

text
s = "AABABBA", k = 1


Output:

text
4


Explanation:

Replace one A with B to get a substring "BBBB" of length 4.

Approach: Sliding Window

We use the Sliding Window technique with a frequency array.

Algorithm
Create a frequency array of size 26 to store character counts.
Use two pointers: left and right to maintain the sliding window.
Expand the window by moving the right pointer.
Update the frequency of the current character.
Track the maximum frequency of any character in the window.
Calculate the number of replacements needed:

replacements = windowSize - maxFreq

If replacements exceed k, shrink the window by moving left.
Update the maximum valid window length.
Return the maximum length.
Java Solution
java
class Solution {
    public int characterReplacement(String s, int k) {

        int[] freq = new int[26];
        int maxfreq = 0;
        int left = 0;
        int maxlen = 0;

        for (int right = 0; right < s.length(); right++) {

            freq[s.charAt(right) - 'A']++;

            maxfreq = Math.max(maxfreq,
                    freq[s.charAt(right) - 'A']);

            if ((right - left + 1) - maxfreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            maxlen = Math.max(maxlen, right - left + 1);
        }

        return maxlen;
    }
}

Important Formula
text
Replacements Needed = Window Size - Maximum Frequency


A window is valid when:

text
Window Size - Maximum Frequency <= k

Complexity Analysis
Time Complexity: O(n) — Each character is visited at most twice.
Space Complexity: O(1) — A fixed-size frequency array of 26 characters.
Key Learnings
Sliding Window technique.
Two Pointers approach.
Character frequency counting.
Finding the longest valid substring.
Optimizing substring problems using frequency arrays.

Conclusion: This problem can be efficiently solved using Sliding Window and a frequency array in O(n) time and O(1) extra space.
