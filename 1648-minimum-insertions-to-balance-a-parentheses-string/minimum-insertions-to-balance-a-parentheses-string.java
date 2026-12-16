class Solution {
    public int minInsertions(String s) {
        int n = s.length();
        int result = 0;
        int count = 0;
        int i = 0;

        while (i < n) {
            if (s.charAt(i) == '(') {
                count++;
                i++;
            } else {
                if (count > 0 && i + 1 != n && s.charAt(i + 1) == ')') {
                    count--;
                    i += 2;
                } else if(count == 0 && i + 1 != n && s.charAt(i + 1) == ')') {
                    result++;
                    i += 2;
                } else if(count > 0) {
                    count--;
                    result++;
                    i++;
                } else {
                    // Handles when count == 0 and a single ')' is not followed by another ')'
                    result+=2;
                    i++;
                }
            }
        }

        return result + 2 * count;
    }
}