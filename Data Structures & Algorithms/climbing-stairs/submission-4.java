class Solution {
    public int climbStairs(int n) {
        int[] cache = new int[n+1];
        Arrays.fill(cache, -1);
        cache[0] = 1; cache[1] = 1;
        return helper(cache, n);
    }

    int helper(int[] cache, int n) {
        if(cache[n] != -1) return cache[n];
        cache[n] = helper(cache, n-1) + helper(cache, n-2);
        return cache[n];
    }
}
