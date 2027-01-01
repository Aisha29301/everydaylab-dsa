/* On LeetCode, isBadVersion(int version) is already given in the VersionControl class. */
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1, right = n;
        while (left < right) {
            int mid = left + (right - left) / 2;    // safe, no overflow
            if (isBadVersion(mid)) {
                right = mid;                        // mid can be the answer, so keep it
            } else {
                left = mid + 1;                     // answer is after mid
            }
        }
        return left;
    }
}
