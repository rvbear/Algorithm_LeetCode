class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];

        Arrays.fill(last, -1);

        long dp = 0;
        long answer = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int p = last[c];
            
            dp = dp + i - p;
            answer += dp;
            last[c] = i;
        }

        return answer;
    }
}
