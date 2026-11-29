
class Solution {
    public String toGoatLatin(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            char c = Character.toLowerCase(w.charAt(0));

            if ("aeiou".indexOf(c) == -1) {
                w = w.substring(1) + w.charAt(0);
            }

            w += "ma";

            for (int j = 0; j <= i; j++) {
                w += "a";
            }

            ans.append(w);

            if (i < words.length - 1) ans.append(" ");
        }

        return ans.toString();
    }
}
