package ZList.Z_Simple.Z1.Z1_2;

import java.util.*;

public class T3679 {
    class Solution {
        public int minArrivalsToDiscard(int[] arrivals, int w, int m) {
            int res = 0;

            Map<Integer, Integer> map = new HashMap<>();
            for(int i = 0; i < arrivals.length; i++){
                int item = arrivals[i];
                map.put(item, map.getOrDefault(item, 0) + 1);

                int left = (i - w + 1) - 1;
                if(left >= 0 && arrivals[left] != -1){
                    int victim = arrivals[left];
                    map.put(victim, map.get(victim) - 1);
                }

                if(map.get(item) > m){
                    arrivals[i] = -1;
                    res++;
                    map.put(item, map.get(item) - 1);
                }
            }

            return res;
        }
    }

}
