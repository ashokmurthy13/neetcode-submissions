class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> findDuplicate = new HashSet<>();
        for(Integer num : nums) {
            if(findDuplicate.contains(num)) {
                return true;
            } else {
                findDuplicate.add(num);
            }
        }
        return false;
    }
}
