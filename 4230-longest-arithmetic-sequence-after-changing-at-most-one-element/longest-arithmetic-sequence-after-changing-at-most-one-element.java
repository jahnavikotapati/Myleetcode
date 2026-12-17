
import java.util.*;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int m = diff.length;
        int ans = 1;

        // Stores the most recent run for each difference.
        Map<Integer, int[]> lastRun = new HashMap<>();

        int i = 0;

        while (i < m) {
            int j = i;

            // Find the end of the current equal-value run.
            while (j + 1 < m && diff[j + 1] == diff[i]) {
                j++;
            }

            int d = diff[i];
            int len = j - i + 1;

            // Case 1: No replacement needed.
            ans = Math.max(ans, len + 1);

            // Case 2: Extend one position to the left.
            if (i >= 1) {
                ans = Math.max(ans, len + 2);
            }

            // Case 3: Extend two positions to the left.
            if (i >= 2 &&
                diff[i - 2] + diff[i - 1] == 2 * d) {
                ans = Math.max(ans, len + 3);
            }

            // Case 4: Extend one position to the right.
            if (j + 1 < m) {
                ans = Math.max(ans, len + 2);
            }

            // Case 5: Extend two positions to the right.
            if (j + 2 < m &&
                diff[j + 1] + diff[j + 2] == 2 * d) {
                ans = Math.max(ans, len + 3);
            }

            // Case 6: Join two runs of the same difference.
            if (lastRun.containsKey(d)) {
                int[] prev = lastRun.get(d);

                int prevEnd = prev[0];
                int prevLen = prev[1];

                if (i - prevEnd == 3 &&
                    diff[prevEnd + 1] + diff[prevEnd + 2] == 2 * d) {

                    ans = Math.max(
                        ans,
                        prevLen + len + 3
                    );
                }
            }

            lastRun.put(d, new int[]{j, len});

            i = j + 1;
        }

        return Math.min(ans, n);
    }
}
