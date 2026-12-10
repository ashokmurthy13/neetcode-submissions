class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        
        for(char ch : s.toCharArray()) {
            if(!map.containsKey(ch)) {
                map.put(ch, 1);
            } else {
                map.put(ch, map.get(ch) + 1);
            }
        }

        for(char ch : t.toCharArray()) {
            if(!map.containsKey(ch)) {
                map.put(ch, 1);
            } else {
                map.put(ch, map.get(ch) - 1);
            }
        }

        boolean allZero = map.values()
                            .stream()
                            .allMatch(v -> v == 0);

        if(allZero){
            return true;
        }
        return false;
    }
}
