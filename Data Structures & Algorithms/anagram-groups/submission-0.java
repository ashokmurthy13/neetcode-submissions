class Solution {
   public static List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            String parsedString = parseString(str);
            List<String> list;
            if (!map.containsKey(parsedString)) {
                list = new ArrayList<>();
            } else {
                list = map.get(parsedString);
            }
            list.add(str);
            map.put(parsedString, list);
        }
        return (new ArrayList<>(map.values()));
    }

    static String parseString(String str) {
        int[] count = new int[26];

        for (char ch : str.toCharArray()) {
            count[ch - 'a'] += 1;
        }
        return Arrays.toString(count);
    }
}
