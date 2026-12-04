class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] cache = new int[n];
        Arrays.fill(cache, -1);
        return helper(cache, nums, n-1);
    }

    int helper(int[]cache, int[] nums, int i) {
        if(i == 0) return cache[0] = nums[0];
        if(i == 1) return cache[1] = Math.max(nums[0], nums[1]);
        if(cache[i] != -1) return cache[i];
        int taken = helper(cache, nums, i-2) + nums[i]; 
        int notTaken = helper(cache, nums, i-1);
        return cache[i] = Math.max(taken, notTaken);
    }
}
