package ZList.Z_Simple.Z1.Z1_1;

import java.util.*;

public class T1852 {
    class Solution {
        public int[] distinctNumbers(int[] nums, int k) {
            int[] res = new int[nums.length - k + 1];

            Map<Integer, Integer> map = new HashMap<>();

            int left = 0, right = 0;
            while(right < nums.length){
                map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

                if(right - left + 1 > k){
                    map.put(nums[left], map.get(nums[left]) - 1);
                    if(map.get(nums[left]) == 0){
                        map.remove(nums[left]);
                    }
                    left++;
                }

                if(right - left + 1 == k){
                    res[left] = map.size();
                }

                right++;
            }

            return res;
        }
    }
}
