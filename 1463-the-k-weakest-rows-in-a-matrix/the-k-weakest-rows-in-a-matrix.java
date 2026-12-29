class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>((p1, p2) -> {
    if (!p1.getValue().equals(p2.getValue())) {
        return p1.getValue() - p2.getValue();
    }
    return p1.getKey() - p2.getKey();
});

        int r=mat.length,c=mat[0].length;
        for(int i=0;i<r;i++){
            int sum=0;
            for(int j=0;j<c;j++){
                sum+=mat[i][j];
            }
            pq.offer(new Pair(i,sum));
        }
        int [] arr= new int [k];
        int i=0;
        while (i<k){
            arr[i]=pq.poll().getKey();
            i++;
        }
        return arr;
    }
}