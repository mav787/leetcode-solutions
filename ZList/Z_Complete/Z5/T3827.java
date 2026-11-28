package ZList.Z_Complete.Z5;

import java.util.*;

public class T3827 {
    class Solution {
        public int countMonobit(int n) {
            // all 0s: 0
            // all 1s: 2^x - 1

            int res = 0;
            int i = 0;
            while((1 << i) - 1 <= n){
                res++;
                i++;
            }

            return res;
        }
    }

}
