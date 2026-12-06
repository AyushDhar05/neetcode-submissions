class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n  = cost.length;
        int[] cache = new int[n+2];
        Arrays.fill(cache, -1);
        return helper(cost, cache, n + 1);
    }

    int helper(int[] cost, int[] cache, int s) {
        if(s <= 2) return 0;
        if(cache[s] != -1) return cache[s];
        return cache[s] = Math.min(helper(cost, cache, s-2) + cost[s-3], 
                                    helper(cost, cache, s-1) + cost[s-2]);
    }
}
