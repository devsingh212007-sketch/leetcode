
import java.util.*;

class Solution {
    public List<String> commonChars(String[] words) {
        int[] count = new int[26];
        Arrays.fill(count, 1000);

        for (String w : words) {
            int[] temp = new int[26];

            for (char c : w.toCharArray())
                temp[c - 'a']++;

            for (int i = 0; i < 26; i++)
                count[i] = Math.min(count[i], temp[i]);
        }

        List<String> ans = new ArrayList<>();

        for (int i = 0; i < 26; i++)
            while (count[i]-- > 0)
                ans.add("" + (char)(i + 'a'));

        return ans;
    }
}
