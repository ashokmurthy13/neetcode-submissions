class Solution {
    public int lengthOfLongestSubstring(String s) {
                int start = 0;
        int end = 0;
        int maxCount = 0;
        Set<Character> set = new HashSet<>();

        while(end < s.length()) {
            
                char ch = s.charAt(end);
                if(set.contains(ch)) {
                    maxCount = Math.max(maxCount, (end - start));
                    set.remove(s.charAt(start));
                    start++;
                } else {
                    set.add(ch);
                    end++;
                }
        }
        return Math.max(maxCount, (end-start));
    }
}
