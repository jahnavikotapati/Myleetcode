
class Solution {

    static class LiChaoTree {
        long[] x;
        long[] m;
        long[] b;
        boolean[] used;
        int size;

        LiChaoTree(long[] coordinates) {
            x = coordinates;
            size = x.length;

            m = new long[4 * size];
            b = new long[4 * size];
            used = new boolean[4 * size];
        }

        long evaluate(long slope, long intercept, long point) {
            return slope * point + intercept;
        }

        void addLine(long slope, long intercept) {
            addLine(1, 0, size - 1, slope, intercept);
        }

        void addLine(int node, int left, int right,
                     long slope, long intercept) {

            if (!used[node]) {
                m[node] = slope;
                b[node] = intercept;
                used[node] = true;
                return;
            }

            int mid = (left + right) / 2;

            boolean betterLeft =
                evaluate(slope, intercept, x[left]) <
                evaluate(m[node], b[node], x[left]);

            boolean betterMid =
                evaluate(slope, intercept, x[mid]) <
                evaluate(m[node], b[node], x[mid]);

            if (betterMid) {
                long tempM = m[node];
                long tempB = b[node];

                m[node] = slope;
                b[node] = intercept;

                slope = tempM;
                intercept = tempB;
            }

            if (left == right) {
                return;
            }

            if (betterLeft != betterMid) {
                addLine(node * 2, left, mid, slope, intercept);
            } else {
                addLine(node * 2 + 1, mid + 1, right,
                        slope, intercept);
            }
        }

        long query(long point) {
            return query(1, 0, size - 1, point);
        }

        long query(int node, int left, int right, long point) {

            long result = Long.MAX_VALUE / 4;

            if (used[node]) {
                result = evaluate(m[node], b[node], point);
            }

            if (left == right) {
                return result;
            }

            int mid = (left + right) / 2;

            if (point <= x[mid]) {
                return Math.min(result,
                    query(node * 2, left, mid, point));
            } else {
                return Math.min(result,
                    query(node * 2 + 1, mid + 1, right, point));
            }
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i - 1];
            prefixCost[i] = prefixCost[i - 1] + cost[i - 1];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        java.util.Arrays.fill(prev, INF);

        prev[0] = 0;

        long answer = INF;

        for (int j = 1; j <= n; j++) {

            int len = n - j + 1;

            long[] coordinates = new long[len];

            for (int r = j; r <= n; r++) {
                coordinates[r - j] =
                    prefixNums[r] + (long) k * j;
            }

            LiChaoTree tree = new LiChaoTree(coordinates);

            java.util.Arrays.fill(curr, INF);

            for (int r = j; r <= n; r++) {

                int l = r - 1;

                if (prev[l] != INF) {

                    long slope = -prefixCost[l];
                    long intercept = prev[l];

                    tree.addLine(slope, intercept);
                }

                long x = prefixNums[r] + (long) k * j;

                long best = tree.query(x);

                curr[r] =
                    x * prefixCost[r] + best;
            }

            answer = Math.min(answer, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return answer;
    }
}
