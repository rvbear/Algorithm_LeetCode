class Solution {
    public long subArrayRanges(int[] nums) {
        long answer = 0;
        int n = nums.length;

        for (int i = 0; i < n - 1; i++) {
            int min = nums[i];
            int max = nums[i];

            for (int j = i + 1; j < n; j++) {
                min = Math.min(nums[j], min);
                max = Math.max(nums[j], max);
                answer += max - min;
            }
        }

        return answer;
    }
}
