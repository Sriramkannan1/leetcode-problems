class Solution {
    public int largestInteger(int num) {
        PriorityQueue<Integer> oddPq = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> evenPq = new PriorityQueue<>(Collections.reverseOrder());
        String s = String.valueOf(num);
        for (char c : s.toCharArray()) {
            int digit = c - '0';
            if (digit % 2 == 0) {
                evenPq.offer(digit);
            } else {
                oddPq.offer(digit);
            }
        }
        int max = 0;
        for (char c : s.toCharArray()) {
            int digit = c - '0';
            if (digit % 2 == 0) {
                max = max * 10 + evenPq.poll();
            } else {
                max = max * 10 + oddPq.poll();
            }
        }
        return max;
    }
}
