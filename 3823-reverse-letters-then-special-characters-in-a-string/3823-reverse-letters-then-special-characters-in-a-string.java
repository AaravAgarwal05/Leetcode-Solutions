class Solution {
    public String reverseByType(String s) {
        List<Character> alphabets = new ArrayList<>(), specialCharacters = new ArrayList<>();

        for(char ch : s.toCharArray()) {
            if(ch >= 'a' && ch <= 'z') {
                alphabets.add(ch);
            } else {
                specialCharacters.add(ch);
            }
        }

        StringBuilder sb = new StringBuilder();
        int idx1 = alphabets.size() - 1, idx2 = specialCharacters.size() - 1;

        for(char ch : s.toCharArray()) {
            if(ch >= 'a' && ch <= 'z') {
                sb.append(alphabets.get(idx1--));
            } else {
                sb.append(specialCharacters.get(idx2--));
            }
        }

        return sb.toString();
    }
}