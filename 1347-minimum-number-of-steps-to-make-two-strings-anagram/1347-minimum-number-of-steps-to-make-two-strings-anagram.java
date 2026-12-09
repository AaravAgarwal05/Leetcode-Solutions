class Solution {
    public int minSteps(String s, String t) {
        char[] freq = new char[26];

        for(char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        for(char ch : t.toCharArray()) {
            if(freq[ch - 'a'] == 0) {
                continue;
            }

            freq[ch - 'a']--;
        }

        int count = 0;

        for(int val : freq) {
            count += val;
        }

        return count;
    }
}