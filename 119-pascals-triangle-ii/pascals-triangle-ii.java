class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> res=new ArrayList<>();
        res.add(new ArrayList<>(Arrays.asList(1)));
        for(int i=1;i<=rowIndex;i++){
            List<Integer> arr=new ArrayList<>();
            List<Integer> prev=res.get(i-1);
            arr.add(1);
            for(int j=1;j<i;j++){
                arr.add(prev.get(j-1)+prev.get(j));
            }
            arr.add(1);
            res.add(arr);
        }
        return res.get(rowIndex);
    }
}