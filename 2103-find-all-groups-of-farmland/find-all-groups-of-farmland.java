
class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> result = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Found the top-left corner of a group
                if (land[i][j] == 1) {

                    int bottom = i;
                    int right = j;

                    // Find the bottom row
                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    // Find the rightmost column
                    while (right + 1 < n &&
                           land[i][right + 1] == 1) {
                        right++;
                    }

                    // Store coordinates
                    result.add(new int[]{i, j, bottom, right});

                    // Mark this group as visited
                    for (int r = i; r <= bottom; r++) {
                        for (int c = j; c <= right; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
