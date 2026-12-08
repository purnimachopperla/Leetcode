class Solution {
    public double power(double x, long n)
    {
        if(n==0)
        {
            return 1.0;
        }
        double half=power(x,n/2);
        if(n%2==0)
        {
            return half*half;
        }
        return x*half*half;
        
    }
    public double myPow(double x, int n) {
        long pow=n;
        if(n<0)
        {
            pow=pow*-1;
            return 1/power(x,pow);
        }
        return power(x,pow);
    }
}