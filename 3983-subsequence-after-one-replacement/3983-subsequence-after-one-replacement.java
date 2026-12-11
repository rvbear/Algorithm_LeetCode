class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];

        Arrays.fill(pre, m + 1);
        Arrays.fill(suf, -1);

        pre[0] = 0;

        for (int i = 0, j = 0; i < m && j < n; i++) {
            if (t.charAt(i) == s.charAt(j)) {
                pre[++j] = i + 1;
            }
        }

        suf[n] = m;

        for (int i = m - 1, j = n; i >= 0 && j > 0; i--) {
            if (t.charAt(i) == s.charAt(j - 1)) {
                suf[--j] = i;
            }
        }

        for (int i = 0; i < n; i++) {
            if (pre[i] < suf[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
