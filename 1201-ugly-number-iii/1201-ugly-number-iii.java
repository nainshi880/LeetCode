class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = (long) n * Math.min(a, Math.min(b, c));

        long ab = lcm(a, b, high);
        long ac = lcm(a, c, high);
        long bc = lcm(b, c, high);
        long abc = lcm(ab, c, high);

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long lcm(long a, long b, long limit) {
        if (a > limit || b > limit) {
            return limit + 1;
        }

        long gcd = gcd(a, b);
        long reduced = a / gcd;

        if (reduced > limit / b) {
            return limit + 1;
        }

        return reduced * b;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
    
