
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;

        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {

                if (index >= s.length() || s.charAt(index) != word.charAt(j)) {
                    return false;
                }

                index++;
            }

            if (index == s.length()) {
                return true;
            }
        }

        return false;
    }
}
