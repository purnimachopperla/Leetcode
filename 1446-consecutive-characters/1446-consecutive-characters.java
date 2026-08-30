class Solution {
    public int maxPower(String s) {
        int sum=1;
        int maxsum=1;
        for(int i=0;i<s.length()-1;i++)
        {
            char ch=s.charAt(i);
            char ch1=s.charAt(i+1);
            if(ch == ch1)
            {
                sum++;
                maxsum=Math.max(sum,maxsum);
            }
            else
            {
                sum=1;
            }
        }
        return maxsum;
    }
}