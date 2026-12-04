class Solution {
    public int rob(int[] nums) {
        int prev2 = 0;
        int prev1 = nums[0];
        int n = nums.length;

        if(n == 1) return prev1;

        int res = -1;
        for(int i = 1; i <= n - 1; i++) {
            res = Math.max(prev2 + nums[i], prev1);
            prev2 = prev1;
            prev1 = res;
        } 

        return res;
    }
}
