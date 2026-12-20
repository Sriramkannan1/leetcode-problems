class Solution {
    public int uniquePathsWithObstacles(int[][] og) {
        int r=og.length;
        int c=og[0].length;
        if (og[0][0] == 1 || og[r - 1][c - 1] == 1) {
            return 0;
        }
        int [][] dp=new int [r][c];
        for(int i=0;i<r;i++){
            if (og[i][0]==1){
                while (i<r){
                    dp[i][0]=0;
                    i++;
                }  
            }
            else{
                dp[i][0]=1;
            }
        }
        for(int j=0;j<c;j++){
            if (og[0][j]==1){
                while(j<c){
                    dp[0][j]=0;
                    j++;
                }
            }
            else{
                dp[0][j]=1;
            }
        }
        for (int i=1;i<r;i++){
            for (int j=1;j<c;j++){
                if (og[i][j]==1){
                    dp[i][j]=0;
                }
                else{
                    dp[i][j]=dp[i-1][j]+dp[i][j-1];
                }
            }
        }
        return dp[r-1][c-1];
    }
}