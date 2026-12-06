class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int prev = 0, prev2 = 0;
        int res = 0;
        int n = cost.length;
        
        for(int i = 2; i < n; i++) {
            res = Math.min(prev+cost[i-1], prev2 + cost[i-2]);
            prev2 = prev;
            prev = res;
        }
        
        return Math.min(prev + cost[n-1], prev2 + cost[n-2]);
    }
}
