class Solution {
    public boolean isAnagram(String s, String t) {
        int[] sf = new int[26];
        for(char ch: s.toCharArray()) {
            sf[ch-'a']++;
        }

        int[] tf = new int[26];
        for(char ch: t.toCharArray()) {
            tf[ch-'a']++;
        }

        return Arrays.equals(sf, tf);
    }
}
