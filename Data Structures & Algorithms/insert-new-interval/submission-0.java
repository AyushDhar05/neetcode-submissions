class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int i = 0;
        int n = intervals.length;

        while(i < n && intervals[i][1] < newInterval[0]) {
            res.add(intervals[i]);
            i++;
        }

        int startTime = newInterval[0];
        int endTime = newInterval[1];

        while(i < n && intervals[i][0] <= newInterval[1]) {
            startTime = Math.min(startTime, intervals[i][0]);
            endTime = Math.max(endTime, intervals[i][1]);
            i++;
        }

        res.add(new int[] {startTime, endTime});

        while(i < n) {
            res.add(intervals[i++]);
        }

        return res.toArray(new int[res.size()][]);

    }
}
