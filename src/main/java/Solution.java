class Solution {
    public int maxNumberOfBalloons(String text) {
        int[] fr = new int[26];
        for (char ch : text.toCharArray()) {
            fr[ch - 'a']++;
        }
        int min = Integer.MAX_VALUE;
        char[] b = {'b', 'a', 'l', 'o', 'n'};
        for (char ch : b) {
            if (ch == 'l' || ch == 'o') {
                min = Math.min(fr[ch - 'a'] / 2, min);
            } else min = Math.min(fr[ch - 'a'], min);
        }
        return min;
    }
}