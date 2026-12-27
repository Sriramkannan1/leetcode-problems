class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n=score.length;
        String [] ans=new String[n];
        PriorityQueue<Pair<Integer,Integer>> maxheap=new PriorityQueue<>((p1,p2)->(p2.getValue()-p1.getValue()));
        for(int i=0;i<n;i++){
            maxheap.add(new Pair(i,score[i]));
        }
        int place=1;
        while (!maxheap.isEmpty()){
            Pair<Integer,Integer> top=maxheap.poll();
            int cur=top.getKey();
            if (place==1){
                ans[cur]="Gold Medal";
            }
            else if(place==2){
                ans[cur]="Silver Medal";
            }
            else if(place==3){
                ans[cur]="Bronze Medal";
            }
            else{
                ans[cur]=String.valueOf(place);
            }
            place++;

        }
        return ans;
        
    }
}