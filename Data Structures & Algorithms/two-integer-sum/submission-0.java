class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int idx = 0; idx < nums.length; idx++) {
            int complement = target - nums[idx];
            if(!map.containsKey(complement)) {
                map.put(nums[idx], idx);
            } else {
                return new int[]{map.get(complement), idx};
            }
        }
        return new int[]{0,0};
    }
}
