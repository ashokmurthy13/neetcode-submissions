class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;
        // naive approach
        char[] source = s.toCharArray();
        char[] target = t.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        for(char c : source) { // O(m)
            if(map.containsKey(c)) {
                map.put(c, map.getOrDefault(c, 1) + 1);
            } else {
                map.put(c, 1);
            }
        }
        for(char c : target) { // O(n)
            if(map.containsKey(c)) {
                map.put(c, map.getOrDefault(c, 1) - 1);
            }
        }
        Set<Character> set = map.keySet();
        for(char c : set) {
            if(map.get(c) != 0) {
                return false;
            }
        }
        return true;
        // Time Complexity : O(n)
        // Space Complexity : O(n)
    }
}
