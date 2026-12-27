package ZList.Z_Simple.Z1.Z1_1;

import java.util.*;

public class T1100 {
    class Solution {
        public int numKLenSubstrNoRepeats(String s, int k) {
            int res = 0;
            Map<Character, Integer> map = new HashMap<>();

            // [left, right]
            int left = 0, right = 0;
            while(right < s.length()){
                char rc = s.charAt(right);
                map.put(rc, map.getOrDefault(rc, 0) + 1);

                if(right - left + 1 > k){
                    char lc = s.charAt(left);
                    map.put(lc, map.get(lc) - 1);
                    if(map.get(lc) == 0){
                        map.remove(lc);
                    }

                    left++;
                }

                if(right - left + 1 == k && map.size() == k){
                    res++;
                }
                right++;
            }

            return res;
        }
    }

}
