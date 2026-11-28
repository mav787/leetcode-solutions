package ZList.Z_Complete.Z5;

import java.util.*;

public class T3226 {
    class Solution {
        public int minChanges(int n, int k) {
            int diff = n ^ k;
            // if anywhere where diff[i] == 1 && n[i] == 0
            // return -1

            if((diff & n) != diff){
                return -1;
            }

            // else return Integer.bitCount(diff)
            return Integer.bitCount(diff);

        }
    }

}
