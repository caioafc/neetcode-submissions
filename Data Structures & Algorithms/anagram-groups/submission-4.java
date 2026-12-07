class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs) {
            String index = indexStr(str);
            map.computeIfAbsent(index, k -> new ArrayList<>()).add(str);
        }


        return new ArrayList<>(map.values());
    }

    private String indexStr(String str) {
        int[] arr = new int[26];

        for(char c : str.toCharArray()) {
            arr[c - 'a']++;
        }

        return Arrays.toString(arr);
    }
}
