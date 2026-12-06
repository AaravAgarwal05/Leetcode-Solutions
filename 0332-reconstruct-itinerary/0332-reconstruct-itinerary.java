class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, List<String>> adjacencyMatrix = new HashMap<>();
        Map<String, Integer> outDegree = new HashMap<>(), inDegree = new HashMap<>();

        for(List<String> ticket : tickets) {
            String d = ticket.get(0), a = ticket.get(1);
            adjacencyMatrix.putIfAbsent(d, new ArrayList<>());
            adjacencyMatrix.get(d).add(a);
            outDegree.put(d, outDegree.getOrDefault(d, 0) + 1);
            inDegree.put(a, inDegree.getOrDefault(a, 0) + 1);
        }

        for(String key : adjacencyMatrix.keySet()) {
            Collections.sort(adjacencyMatrix.get(key));
        }

        List<String> res = new ArrayList<>();
        Stack<String> stack = new Stack<>();
        stack.push("JFK");

        while(!stack.isEmpty()) {
            String curr = stack.peek();

            if(adjacencyMatrix.getOrDefault(curr, new ArrayList<>()).size() > 0) {
                String next = adjacencyMatrix.get(curr).removeFirst();
                stack.push(next);
            } else {
                res.add(curr);
                stack.pop();
            }
        }

        Collections.reverse(res);

        return res;
    }
}