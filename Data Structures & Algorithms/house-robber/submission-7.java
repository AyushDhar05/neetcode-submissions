class Solution {
    public int rob(int[] nums) {
        // till n = max(till n-1, till n - 2 + house(n))

        int n = nums.length;
        int[] cache = new int[n+1];
        Arrays.fill(cache, -1);
        return helper(nums, n, cache);
    }

    int helper(int[] nums, int h, int[] cache) {
        if(h==0) return 0;
        if(h==1) return nums[0];
        if(cache[h] != -1) return cache[h];
        int taken = helper(nums, h - 2, cache) + nums[h-1];
        int notTkn = helper(nums, h - 1, cache);
        return cache[h] = Math.max(taken, notTkn);
    }
}
