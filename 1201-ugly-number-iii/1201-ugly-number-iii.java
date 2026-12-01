class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lab = lcm(a, b);
        long lbc = lcm(b, c);
        long lca = lcm(c, a);
        long labc = lcm(lab, c);
        long l = 1;
        long h = 2L * (long)10e9;

        while(l < h) {
            long mid = l + (h - l) / 2;
            if(ugly(mid, a, b, c, lab, lbc, lca, labc) >= n) {
                h = mid;
            } else {
                l = mid + 1;
            }
        }

        return (int)l;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    private long gcd(long x, long y) {
        while(y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }

        return x;
    }

    private long ugly(long x, long a, long b, long c, long lab, long lbc, long lca, long labc) {
        return x / a + x / b + x / c - x / lab - x / lbc - x / lca + x / labc;
    }
}