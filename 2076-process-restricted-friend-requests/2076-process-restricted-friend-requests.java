class Solution {
    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = IntStream.range(0, n).toArray();
        BitSet[] friends = new BitSet[n], banned = new BitSet[n];

        for (int i = 0; i < n; i++) {
            friends[i] = new BitSet(n);
            friends[i].set(i);
            banned[i] = new BitSet(n);
        }

        for (int[] restriction : restrictions) {
            int x = restriction[0], y = restriction[1];
            banned[x].set(y);
            banned[y].set(x);
        }

        boolean[] answer = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]), v = find(requests[i][1]);
            boolean ok = !friends[u].intersects(banned[v]);

            if (ok) {
                parent[v] = u;
                friends[u].or(friends[v]);
                banned[u].or(banned[v]);
            }

            answer[i] = ok;
        }

        return answer;
    }

    private int find(int i) {
        while (parent[i] != i) {
            i = parent[i] = parent[parent[i]];
        }

        return i;
    }
}
