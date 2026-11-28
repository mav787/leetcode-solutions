package ZList.Z_Simple.Z1.Z1_1;

import java.util.*;

public class T2841 {
    class Solution {
        public long maxSum(List<Integer> nums, int m, int k) {
            long res = 0;
            long sum = 0;

            Map<Integer, Integer> map = new HashMap<>();
            int left = 0, right = 0;

            // [left, right]

            while(right < nums.size()){
                map.put(nums.get(right), map.getOrDefault(nums.get(right), 0) + 1);
                sum += nums.get(right);

                if(right - left + 1 > k){
                    map.put(nums.get(left), map.get(nums.get(left)) - 1);
                    if(map.get(nums.get(left)) == 0){
                        map.remove(nums.get(left));
                    }
                    sum -= nums.get(left);
                    left++;
                }

                if(right - left + 1 == k){
                    if(map.size() >= m){
                        res = Math.max(res, sum);
                    }
                }

                right++;
            }

            return res;
        }
    }

}
