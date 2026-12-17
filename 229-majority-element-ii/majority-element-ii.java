class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int times=nums.length/3;
        for (int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer> arr=new ArrayList<>();
        for (Map.Entry <Integer,Integer> val:map.entrySet()){
            if (val.getValue()>times){
                arr.add(val.getKey());
            }
        }
        return arr;
    }
}