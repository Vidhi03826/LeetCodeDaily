
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Sort frequencies
        Arrays.sort(freq);

        int ans = 0;

        // Delete the least frequent characters
        for (int i = 0; i < 26 - k; i++) {
            ans += freq[i];
        }

        return ans;
    }
}
