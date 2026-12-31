// LeetCode 3964: Minimum Lights to Illuminate a Road
// Time: O(n), Space: O(n)

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] == 0) continue;
            int left = Math.max(0, i - lights[i]);
            int right = Math.min(n - 1, i + lights[i]);
            diff[left]++;
            diff[right + 1]--;
        }
        int on = 0, dark = 0, bulbs = 0;
        for (int i = 0; i < n; i++) {
            on += diff[i];
            if (on > 0) { dark = 0; continue; }
            if (dark % 3 == 0) bulbs++;
            dark++;
        }
        return bulbs;
    }

    // Runs the two examples from the video
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.minLights(new int[]{0, 0, 0, 2, 0}));          // 1
        System.out.println(s.minLights(new int[]{0, 0, 0, 0, 0, 1, 1, 0})); // 2
    }
}
