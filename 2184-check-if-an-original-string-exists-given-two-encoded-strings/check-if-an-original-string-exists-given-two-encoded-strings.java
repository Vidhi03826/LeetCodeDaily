
import java.util.*;

class Solution {
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        visited.clear();
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Parse numbers from s1
        int num = 0;
        for (int k = i; k < Math.min(i + 3, s1.length()); k++) {
            if (!Character.isDigit(s1.charAt(k))) break;

            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                return true;
            }
        }

        // Parse numbers from s2
        num = 0;
        for (int k = j; k < Math.min(j + 3, s2.length()); k++) {
            if (!Character.isDigit(s2.charAt(k))) break;

            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(s1, s2, i, k + 1, diff - num)) {
                return true;
            }
        }

        // s1 has extra characters to match
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {
            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // s2 has extra characters to match
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {
            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both current characters are letters
        if (diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))) {

            if (s1.charAt(i) == s2.charAt(j)) {
                if (dfs(s1, s2, i + 1, j + 1, 0)) {
                    return true;
                }
            }
        }

        visited.add(key);
        return false;
    }
}
