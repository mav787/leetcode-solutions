package ZList.Z_Simple.Z1.Z1_1;

import java.util.*;

public class T1176 {
    class Solution {
        public int dietPlanPerformance(int[] calories, int k, int lower, int upper) {
            int res = 0;
            int sum = 0;

            int left = 0, right = 0;

            // [left, right]
            while(right < calories.length){
                sum += calories[right];

                if(right - left + 1 > k){
                    sum -= calories[left];
                    left++;
                }

                if(right - left + 1 == k){
                    if(sum < lower){
                        res--;
                    }
                    else if(sum > upper){
                        res++;
                    }
                }

                right++;
            }

            return res;
        }
    }

}
