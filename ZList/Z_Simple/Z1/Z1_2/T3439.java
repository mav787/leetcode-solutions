package ZList.Z_Simple.Z1.Z1_2;

import java.util.*;

public class T3439 {
    class Solution {
        public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
            int n = startTime.length;
            int[] gaps = new int[n + 1];

            // Calculate the free time between meetings.
            gaps[0] = startTime[0];
            gaps[n] = eventTime - endTime[n - 1];

            for(int i = 1; i < n; i++){
                gaps[i] = startTime[i] - endTime[i - 1];
            }

            int res = 0;
            int sum = 0;

            // Find the maximum sum of k + 1 consecutive gaps.
            for(int i = 0; i <= n; i++){
                sum += gaps[i];

                if(i >= k){
                    res = Math.max(res, sum);
                    sum -= gaps[i - k];
                }
            }

            return res;
        }
    }
}
