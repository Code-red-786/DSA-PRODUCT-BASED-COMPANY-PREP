class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());

        for(int stone:stones){
                max.offer(stone);
        }
        while(max.size()>1){
            int x=max.poll();
            int y=max.poll();
        if(x!=y) max.offer(x-y);
        }

        if(max.isEmpty()) return 0;
        else return max.peek();
    }
}
