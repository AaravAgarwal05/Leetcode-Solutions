class Solution {
    public String oddString(String[] words) {
        Map<String, List<Integer>> map = new HashMap<>();
        int counter = 0;

        for(String word : words) {
            StringBuilder sb = new StringBuilder();

            for(int i = 1; i < word.length(); i++) {
                sb.append(Integer.toString(word.charAt(i) - word.charAt(i - 1)));
                sb.append(',');
            }

            map.computeIfAbsent(sb.toString(), k -> new ArrayList<>()).add(counter++);
        }

        for(String key : map.keySet()) {
            if(map.get(key).size() == 1) {
                return words[map.get(key).get(0)];
            }
        }

        return "";
    }
}