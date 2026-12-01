class Solution {
    public int nthUglyNumber(int n,int a,int b,int c) {
        long low=1,high=2000000000L;
        while(low<high) {
            long mid=low+(high-low)/2;
            if(count(mid,a,b,c)>=n) high=mid;
            else low=mid+1;
        }
        return (int)low;
    }
    private long count(long x,long a,long b,long c) {
        long ab=lcm(a,b,x);
        long ac=lcm(a,c,x);
        long bc=lcm(b,c,x);
        long abc=lcm(ab,c,x);
        return x/a+x/b+x/c-x/ab-x/ac-x/bc+x/abc;
    }
    private long gcd(long a,long b) {
        while(b!=0) {
            long t=a%b;
            a=b;
            b=t;
        }
        return a;
    }
    private long lcm(long a,long b,long limit) {
        long g=gcd(a,b);
        if(a/g>limit/b) return limit+1;
        return a/g*b;
    }
}