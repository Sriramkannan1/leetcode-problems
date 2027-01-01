class Solution {
    public int minimumOperations(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : nums) {
            if (num > 0) {
                pq.offer(num);
            }
        }
        
        int count = 0;
        while (!pq.isEmpty()) {
            count++;
            int num = pq.poll();
            int b = pq.size();
            
            List<Integer> nextRound = new ArrayList<>();
            while (b > 0) {
                int a = pq.poll() - num;
                if (a > 0) {
                    nextRound.add(a); 
                }
                b--;
            }
            pq.addAll(nextRound);
        }
        
        return count;
    }
}
