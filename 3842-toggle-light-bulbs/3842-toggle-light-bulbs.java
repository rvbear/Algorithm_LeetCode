class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> answer = new ArrayList<>();
        boolean[] arr = new boolean[101];

        for (int i = 0; i < bulbs.size(); i++) {
            int bulb = bulbs.get(i);
            arr[bulb] = !arr[bulb];
        }

        for (int i = 0; i < 101; i++) {
            if (arr[i]) {
                answer.add(i);
            }
        }

        return answer;
    }
}
