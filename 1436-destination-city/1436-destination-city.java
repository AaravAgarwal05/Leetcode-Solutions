class Solution {
    public String destCity(List<List<String>> paths) {
        Map<String, Integer> map = new HashMap<>();

        for(List<String> path : paths) {
            String to = path.get(0);
            String fro = path.get(1);

            map.put(to, map.getOrDefault(to, 0) + 1);
            map.put(fro, map.getOrDefault(fro, 0) - 1);
        }

        for(String key : map.keySet()) {
            if(map.get(key) == -1) {
                return key;
            }
        }

        return "";
    }
}