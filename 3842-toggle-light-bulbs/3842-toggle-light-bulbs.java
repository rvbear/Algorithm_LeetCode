class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> answer = new ArrayList<>();

        for (Integer bulb : bulbs) {
            if (answer.contains(bulb)) {
                answer.remove(bulb);
            } else {
                answer.add(bulb);
            }
        }

        Collections.sort(answer);

        return answer;
    }
}
