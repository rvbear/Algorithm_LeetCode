class Solution {
    public int minDeletion(String s, int k) {
        int[] alphabets = new int[26];
        int temp = 0, answer = 0;

        for (char c : s.toCharArray()) {
            if (alphabets[c - 'a'] == 0) {
                temp++;
            }

            alphabets[c - 'a'] += 1;
        }

        for (int i = 0; i < temp - k; i++) {
            int min = Integer.MAX_VALUE;
            int index = 0;

            for (int j = 0; j < 26; j++) {
                if (alphabets[j] != 0 && min > alphabets[j]) {
                    min = alphabets[j];
                    index = j;
                }
            }

            answer += min;
            alphabets[index] = 0;
        }

        return answer;
    }
}
