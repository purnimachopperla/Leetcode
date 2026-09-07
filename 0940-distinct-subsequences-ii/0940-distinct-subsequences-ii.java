class Solution {
    public int distinctSubseqII(String s) {
        int MOD = 1000000007;
        long dp = 1;
        long[] last = new long[26];
        for (char ch : s.toCharArray()) 
        {
            long previousDp = dp;
            dp = (dp * 2) % MOD;
            dp = (dp - last[ch - 'a'] + MOD) % MOD;
            last[ch - 'a'] = previousDp;
        }
        return (int)((dp - 1 + MOD) % MOD);
    }
}