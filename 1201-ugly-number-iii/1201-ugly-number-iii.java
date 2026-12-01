class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = lcm(A, B), bc = lcm(B, c), ac = lcm(A, C);
        long abc = lcm(ab, C);

        long low = 1;
        long high = Math.min(2_000_000_000L, (long) n * Math.min(a, Math.min(b, c)));

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = mid / A + mid / B + mid / C - mid / ab - mid / bc - mid / ac + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }

        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}
