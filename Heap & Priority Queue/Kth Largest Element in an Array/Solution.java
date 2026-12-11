class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> LE = new PriorityQueue<>();

        for (int num : nums) {
            LE.offer(num);
            if (LE.size() > k)
                LE.poll();
        }
        return LE.peek();
    }
}
