import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>(Arrays.asList(1)));
        for (int i=1;i<numRows;i++){
            List<Integer> prev=res.get(i-1);
            List<Integer> arr= new ArrayList<>();
            arr.add(1);
            for(int j=1;j<i;j++){
                arr.add(prev.get(j-1)+prev.get(j));
            }
            arr.add(1);
            res.add(arr);
        }
        return res;
    }
}