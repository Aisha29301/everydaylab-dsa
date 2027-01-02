class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;                // -1 = no digit yet
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) continue;    // skip letters
            int d = c - '0';                        // character to number
            if (d > first) {
                second = first;                     // old first becomes second
                first = d;
            } else if (d < first && d > second) {
                second = d;                         // between the two
            }
        }
        return second;
    }
}
