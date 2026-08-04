class Solution {
    public int minimumRecolors(String blocks, int k) {
        int n=blocks.length();
        int l=0;
        int r=0;
        int w=0;
        int minl=0;
        for(int i=0;i<k;i++)
        {
            char ch=blocks.charAt(i);
            if(ch=='W')
            {
                w++;
            }
            else
            {
                continue;
            }
        }
        minl=w;
        r=k-1;
        while(r<n-1)
        {
            char c=blocks.charAt(l);
            if(c=='W')
            {
                w--;
            }
            l++;
            r++;
            c=blocks.charAt(r);
            if(c=='W')
            {
                w++;
            }
            minl=Math.min(minl,w);
        }
        return minl;
    }
}