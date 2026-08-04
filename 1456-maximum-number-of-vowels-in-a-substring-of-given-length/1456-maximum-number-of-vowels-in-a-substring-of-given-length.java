class Solution {
    public int maxVowels(String s, int k) {
        int l=0;
        int r=0;
        int cnt=0;
        int n=s.length();
        int maxcnt=Integer.MIN_VALUE;
        for(int i=0;i<k;i++)
        {
            char ch=s.charAt(i);
            if(isVowel(ch))
            {
                cnt++;
            }
        }
        maxcnt=cnt;
        r=k-1;
        while(r<n-1)
        {
            char c=s.charAt(l);
            if(isVowel(c))
            {
                cnt--;
            }
            l++;
            r++;
            c=s.charAt(r);
            if(isVowel(c))
            {
                cnt++;
            }
            maxcnt=Math.max(cnt,maxcnt);
        }
        return maxcnt;
    }
    public boolean isVowel(char ch)
    {
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}