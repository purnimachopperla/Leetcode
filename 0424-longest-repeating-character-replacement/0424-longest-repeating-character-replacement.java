class Solution {
    public int characterReplacement(String s, int k) {

        int left = 0;
        int maxFreq = 0;
        int ans = 0;
        int[] freq = new int[26];
        for (int right = 0; right < s.length(); right++) 
        {
            char ch = s.charAt(right);
            freq[ch - 'A']++;
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);
            int windowLength = right - left + 1;
            int replace = windowLength - maxFreq;
            while (replace > k) 
            {
                freq[s.charAt(left) - 'A']--;
                left++;
                windowLength = right - left + 1;
                replace = windowLength - maxFreq;
            }
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}