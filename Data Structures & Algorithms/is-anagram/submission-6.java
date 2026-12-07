class Solution {
    public boolean isAnagram(String s, String t) {
        int[] sArr = new int[26];
        int[] tArr = new int[26];

        for(char c : s.toCharArray()) {
            int i = c - 'a';
            sArr[i]++;
        }

        for(char c : t.toCharArray()) {
            int i = c - 'a';
            tArr[i]++;
        }

        return Arrays.equals(sArr, tArr);
    }
}
