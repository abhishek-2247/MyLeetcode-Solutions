class Solution {
    public int[][] merge(int[][] intervals) {
        int res[][] = new int[intervals.length][2];
        int ind = 0;
        boolean visited[] = new boolean[intervals.length];

        for (int i = 0; i < intervals.length; i++) {

            if (visited[i])
                continue;

            int start = intervals[i][0];
            int end = intervals[i][1];

            for (int j = i + 1; j < intervals.length; j++) {

                if (visited[j])
                    continue;

                int first = intervals[j][0];
                int sec = intervals[j][1];

                if (start <= sec && first <= end) {

                    start = Math.min(start, first);
                    end = Math.max(end, sec);

                    visited[j] = true;

                    j = i;
                }
            }

            res[ind][0] = start;
            res[ind][1] = end;
            ind++;
        }

        return Arrays.copyOf(res, ind);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna