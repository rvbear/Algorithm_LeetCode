class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length, answer = 0, clean = 0, before = 0, fresh = 0, old = 0;
        double pp = Double.NaN, p = Double.NaN;

        for (int i = 1; i < n; i++) {
            double d = nums[i] - nums[i - 1];
            old = Math.max(d == p ? old + 1 : 0, 2 * d == pp + p ? fresh + 1 : 0);
            fresh = 2 + (2 * pp == p + d ? before : 0);
            before = clean;
            clean = d == p ? clean + 1 : 1;
            answer = Math.max(Math.max(answer, clean + 1), Math.max(fresh, old));
            pp = p;
            p = d;
        }

        return Math.min(answer, n - 1) + 1;
    }
}
