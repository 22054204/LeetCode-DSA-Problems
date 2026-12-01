class Solution {
    long x;
    int n,a,b,c;
    public int nthUglyNumber(int n, int a, int b, int c) {
        this.n = n;
        this.a = a;
        this.b = b;
        this.c = c;
        x = (long)n * Math.min(a, Math.min(b, c));
        return (int)BS(1, x);
    }
    public long count(long num){
        return num/a + num/b + num/c - num/lcm(a, b) - num/lcm(b, c) - num/lcm(a, c) + num/lcm(a, lcm(b,c));
    }
    public long BS(long low, long high){
        if(low==high) return low; //or high
        long mid = low+(high-low)/2;
        if(count(mid)<n) return BS(mid+1, high);
        return BS(low, mid);
    }
    public long gcd(long a, long b){
        return b==0?a:gcd(b, a%b);
    }
    public long lcm(long a, long b){
        return a==0||b==0?0:a*(b/gcd(a, b));
    }
}