
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];

        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for(List<Integer> pair : pairs) {
            int p0 = pair.get(0);
            int p1 = pair.get(1);
            int r0 = find(parent, p0);
            int r1 = find(parent, p1);

            if(r0 != r1) {
                parent[r0] = r1;
            }
        }

        Map<Integer, List<Integer>> kMap = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int root = find(parent, i);
            kMap.putIfAbsent(root, new ArrayList<>());
            kMap.get(root).add(i);
        }

        char[] res = s.toCharArray();

        for(List<Integer> indices : kMap.values()) {
            List<Character> temp = new ArrayList<>();

            for(int idx : indices) {
                temp.add(s.charAt(idx));
            }

            Collections.sort(temp);

            int tIdx = 0;

            for(int idx : indices) {
                res[idx] = temp.get(tIdx++);
            }
        }

        return new String(res);
    }

    private int find(int[] parent, int x) {
        if(parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}
