class Solution {
    public int fillCups(int[] amount) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int num:amount){
            if (num > 0) {
                pq.offer(num);
            }
        }
        int count=0;
        while (!pq.isEmpty()){
            if(pq.size()>1){
                int a=pq.poll();
                int b=pq.poll();
                count++;
                a--;
                b--;
                if (a>0)
                pq.offer(a);
                if(b>0)
                pq.offer(b);
            }
            else{
                count += pq.poll();
            }
        }
        return count;
    }
}