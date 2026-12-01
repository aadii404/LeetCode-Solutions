class Solution {

    private long ab, ac, bc, abc;

    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a,b);
        ac = lcm(a,c);
        bc = lcm(b,c);
        abc = lcm(ab,c);
        long l = 1;
        long r = 2_000_000_000L;
        long result = r;

        while(l <= r){
            long mid = l + (r - l) / 2;

            if(uglyNumber(mid, a, b, c) >= n){
                result = mid;
                r = mid - 1;
            }else{
                l = mid + 1;
            }
        }

        return (int) result;
    }

    long uglyNumber(long num, long a, long b, long c){
        long count = (num / a) + (num / b) + (num / c);
        count -= num/ab;
        count -= num/bc;
        count -= num/ac;
        count += num/abc;
        return count;
    }

    private long gcd(long x, long y){
        while(y != 0){
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y){
        return x / gcd(x, y) * y;
    }
}