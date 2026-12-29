class Solution {
    public boolean checkString(String s) {
        int n = s.length();

        int firstB = -1;
        int lastA  = -1;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'a') {
                lastA = i;
            } else if (firstB == -1) {
                firstB = i;
            }
        }

        if (firstB == -1 || lastA == -1)
            return true;

        return lastA < firstB;
    }
}