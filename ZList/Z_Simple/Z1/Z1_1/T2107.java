package ZList.Z_Simple.Z1.Z1_1;

import java.util.*;

public class T2107 {
    class Solution {
        public int shareCandies(int[] candies, int k) {
            int remaining = candies.length - k;
            Map<Integer, Integer> map = new HashMap<>();

            for(int i = 0; i < remaining; i++){
                map.put(candies[i], map.getOrDefault(candies[i], 0) + 1);
            }

            int res = map.size();

            for(int i = 1; i <= remaining; i++){
                map.put(candies[remaining - i], map.get(candies[remaining - i]) - 1);
                if(map.get(candies[remaining - i]) == 0){
                    map.remove(candies[remaining - i]);
                }

                map.put(candies[candies.length - i], map.getOrDefault(candies[candies.length - i], 0) + 1);

                res = Math.max(res, map.size());
            }

            return res;
        }
    }

}
