class Solution {
    public int characterReplacement(String s, int k) {   
        int[] freq = new int[26];
        int res = 0;

        int start = 0;
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            freq[ch - 'A']++;

            while(i - start + 1 > maxFreq(freq) + k) {
                freq[s.charAt(start) - 'A']--;
                start++;
            }

            res = Math.max(res, i - start + 1);
        }

        return res;
    }

    int maxFreq(int[] arr) {
        int res = arr[0];
        for(int val : arr) res = Math.max(res, val);
        return res;
    }
}
