class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int cache[] = new int[n+2];

        for(int i = 3; i <= n + 1; i++) {
            cache[i] = Math.min(cache[i-1] + cost[i-2], cache[i-2] + cost[i-3]);
        }

        return cache[n+1];
    }
}
