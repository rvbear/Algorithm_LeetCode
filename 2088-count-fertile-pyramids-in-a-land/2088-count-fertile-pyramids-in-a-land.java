class Solution {
    public int countPyramids(int[][] grid) {
        int[][] flipped = grid.clone();
        Collections.reverse(Arrays.asList(flipped));

        return count(grid) + count(flipped);
    }

    private int count(int[][] grid) {
        int n = grid[0].length, answer = 0;
        int[] prev = new int[n], cur = new int[n];

        for (int[] row : grid) {
            cur[0] = row[0];
            cur[n - 1] = row[n - 1];

            for (int c = 1; c < n - 1; c++) {
                int above = Math.min(prev[c], Math.min(prev[c - 1], prev[c + 1]));
                cur[c] = row[c] * (above + 1);
                answer += row[c] * above;
            }

            int[] temp = prev;
            prev = cur;
            cur = temp;
        }

        return answer;
    }
}
