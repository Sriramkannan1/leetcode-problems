class Solution {
    public int lastStoneWeight(int[] stones) {
        if (stones.length<2){
            return stones[0];
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int num:stones){
            pq.offer(num);
        }
        while(pq.size()>1){
            int l1=pq.poll();
            int l2=pq.poll();
            if (l1-l2!=0){
                pq.offer(l1-l2);
            }
        }
        if (pq.size()==0){
            return 0;
        }
        return pq.peek();
    }
}