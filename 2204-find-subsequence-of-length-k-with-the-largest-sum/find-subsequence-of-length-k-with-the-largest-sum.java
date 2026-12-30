class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(nums[a], nums[b]));
        for (int i = 0; i < nums.length; i++) {
            pq.offer(i);
            if (pq.size() > k) {
                pq.poll(); 
            }
        }
        int[] indices = new int[k];
        for (int i = 0; i < k; i++) {
            indices[i] = pq.poll();
        }
        Arrays.sort(indices);
        int[] arr = new int[k];
        for (int i = 0; i < k; i++) {
            arr[i] = nums[indices[i]];
        }

        return arr;
    }
}
