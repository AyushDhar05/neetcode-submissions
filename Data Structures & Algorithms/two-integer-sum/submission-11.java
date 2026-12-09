class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numIdx = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int remain = target - nums[i];
            if(numIdx.containsKey(remain)) {
                return new int[] {numIdx.get(remain), i};
            }
            numIdx.put(nums[i], i);
        }

        return null;
    }
}
