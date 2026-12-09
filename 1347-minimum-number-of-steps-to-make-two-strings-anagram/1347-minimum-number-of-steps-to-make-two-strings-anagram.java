class Solution {
    public int minSteps(String s, String t) {
        int count = 0;
        char[] freq = new char[26];

        for(char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        for(char ch : t.toCharArray()) {
            if(freq[ch - 'a'] == 0) {
                count++;
                continue;
            }

            freq[ch - 'a']--;
        }

        return count;
    }
}