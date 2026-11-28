package Z2025.T100_999;

import java.util.*;

public class T424 {
    class Solution {
        public int characterReplacement(String s, int k) {
            int[] count = new int[26];
            int left = 0;
            int res = 0;

            for (int right = 0; right < s.length(); right++) {
                count[s.charAt(right) - 'A']++;

                // Shrink the window until it becomes valid.
                while (right - left + 1 - getMaxFreq(count) > k) {
                    count[s.charAt(left) - 'A']--;
                    left++;
                }

                // Record the longest valid window.
                res = Math.max(res, right - left + 1);
            }

            return res;
        }

        private int getMaxFreq(int[] count) {
            int maxFreq = 0;
            for (int freq : count) {
                maxFreq = Math.max(maxFreq, freq);
            }

            return maxFreq;
        }
    }

}
