class Solution {
    int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] answer = s.toCharArray();

        for (List<Integer> indexs : groups.values()) {
            List<Character> chars = new ArrayList<>();

            for (int index : indexs) {
                chars.add(s.charAt(index));
            }

            Collections.sort(indexs);
            Collections.sort(chars);

            for (int i = 0; i < indexs.size(); i++) {
                answer[indexs.get(i)] = chars.get(i);
            }
        }

        return new String(answer);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
