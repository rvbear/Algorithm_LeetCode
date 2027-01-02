class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;

        for (char c : s.toCharArray()) {
            int temp = c - '0';
            
            if (temp > 9) {
                continue;
            }

            if (first < temp) {
                second = first;
                first = temp;
            } else if (first > temp && temp > second) {
                second = temp;
            }
        }

        return second;
    }
}
