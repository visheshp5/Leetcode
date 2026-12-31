class Solution {
    public List<Integer> getRow(int rowindex) {
        int[][] dp=new int[rowindex+1][rowindex+1];
        for(int i=0;i<rowindex+1;i++){
            dp[i][0]=1;
            dp[i][i]=1;
        }
        for(int i=1;i<rowindex+1;i++){
            for(int j=1;j<i;j++){
                dp[i][j]=dp[i-1][j-1]+dp[i-1][j];
            }
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<rowindex+1;i++){
            if(dp[rowindex][i]==0)break;
            ans.add(dp[rowindex][i]);
        }
        return ans;
    }
}