class Solution {
    public int getDecimalValue(ListNode head) {
        int num=0;
        ListNode dummy = head;
        ArrayList<Integer>arr= new ArrayList<>();
        while(dummy!=null){
            arr.add(dummy.val);
            dummy=dummy.next;
        }
        int n=arr.size();
        for (int i=0;i<n;i++){
            int pow=(int)Math.pow(2,(n-i-1));
            num+=(arr.get(i)*pow);       
        }
        return num;
    }
}