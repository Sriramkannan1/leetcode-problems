class Solution {
    public int[] countBits(int n) {
        int [] dp= new int[n+1];
        dp[0]=0;
        int residual=1;
        for(int i=1;i<=n;i++){
            if (residual*2==i){
                residual=i;
            }
            dp[i]=1+dp[i-residual];
        }
        return dp;
    }
}