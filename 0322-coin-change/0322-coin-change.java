class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp=new int[amount+1];
        return solve(coins,amount,dp);
    }
    private int solve(int[] coins, int amount,int[] dp){
        if(amount==0) return 0;
        if(amount<0) return -1;
        if(dp[amount]!=0) return dp[amount];
        int ans=-1;
        for(int i=0;i<coins.length;i++){
            int res=solve(coins,amount-coins[i],dp);
            if(res!=-1){
                if(ans==-1 || res+1 < ans){
                    ans=res+1;
                }
            }
        }
        dp[amount]=ans;
        return ans;
    }
}