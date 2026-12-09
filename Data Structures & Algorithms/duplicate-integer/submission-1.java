class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if(!seen.contains(num)) {
                seen.add(num);
            } else {
                return true;
            }
        }
        return false;
    }
}