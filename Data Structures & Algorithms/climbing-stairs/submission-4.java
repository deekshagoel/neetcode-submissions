class Solution {
    int[] dp;
    public int climbStairs(int n) {
        //dp = new int[n+1];
        //return countWays(n);
        if(n==1 || n==2){
            return n;
        }
        int one=1, two=2;

        for(int i=3;i<=n;i++){
            int temp = one+two;
            one=two;
            two=temp;
        }
        return two;
    }

    int countWays(int n){
        if(n==1){
            dp[1] = 1;
        }
        if(n==2){
            dp[2] = 2;
        }
        if(dp[n] != 0){
            return dp[n];
        }
        dp[n] = countWays(n-1) + countWays(n-2);
        return dp[n];
    }
}
