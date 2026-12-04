class Solution {
    public int maxRepeating(String sequence, String word) {
        StringBuilder sb = new StringBuilder();
        sb.append(word);
        int c = 0;

        while(sequence.contains(sb.toString())) {
            sb.append(word);
            c++;
        }

        return c;
    }
}