class Solution {
    public int gcdOfOddEvenSums(int n) {
        int evesum=0,oddsum=0;
        for(int i=1;i<=2*n;i++)
        {
            if(i%2==0)
            {
                evesum+=i;
            }
            else
            {
                oddsum+=i;
            }
        }
        int gcd=1;
        for(int i=1;i<=evesum;i++)
        {
            if((evesum%i==0)&& (oddsum%i==0))
            {
                gcd=i;
            }
        }
        return gcd;
    }
}