class Solution {
    public int minimumOperationsToMakeKPeriodic(String word, int k) {
        Map<String, Integer> map = new HashMap<>();
        int maxFreq = 0;

        for(int i = 0; i < word.length(); i += k) {
            String temp = word.substring(i, i + k);
            map.put(temp, map.getOrDefault(temp, 0) + 1);
            maxFreq = Math.max(maxFreq, map.get(temp));
        }

        return word.length() / k - maxFreq;
    }
}