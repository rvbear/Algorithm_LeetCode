class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();

        for (int[] edge : pairs) {
            adj.computeIfAbsent(edge[0], k -> new ArrayDeque<>()).push(edge[1]);
            balance.put(edge[0], balance.getOrDefault(edge[0], 0) + 1);
            balance.put(edge[1], balance.getOrDefault(edge[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        int[][] answer = new int[pairs.length][2];
        int writeIndex = pairs.length - 1;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);

        int prevNode = -1;
        boolean hasPrev = false;

        while (!st.isEmpty()) {
            int cur = st.peek();
            Deque<Integer> neighbors = adj.get(cur);

            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pop();
                st.push(next);
            } else {
                st.pop();

                if (hasPrev) {
                    answer[writeIndex--] = new int[] {cur, prevNode};
                }

                prevNode = cur;
                hasPrev = true;
            }
        }

        return answer;
    }
}
