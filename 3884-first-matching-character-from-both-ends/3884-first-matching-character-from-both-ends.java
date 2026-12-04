class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length(), answer = -1;

        for (int i = 0; i < n / 2 + 1; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                answer = i;
                break;
            }
        }

        return answer;
    }
}
