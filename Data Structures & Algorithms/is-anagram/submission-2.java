class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sArr = s.toCharArray(); // O(n)
        char[] tArr = t.toCharArray(); // O(m)
        Arrays.sort(sArr); // O(n log n)
        Arrays.sort(tArr); // O(m log m)
        String ss = new String(sArr);
        String tt = new String(tArr);
        if(ss.equals(tt)){
            return true;
        }
        return false;
    }
}
