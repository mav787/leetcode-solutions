package ZList.Z_Simple.Z1.Z1_2;

import java.util.*;

public class T1052 {
    class Solution {
        public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
            int res = 0;
            for(int i = 0; i < customers.length; i++){
                if(grumpy[i] == 0){
                    res += customers[i];
                }
            }

            int left = 0, right = 0;
            int curr = res;
            while(right < customers.length){
                if(grumpy[right] == 1){
                    curr += customers[right];
                }

                if(right - left + 1 > minutes){
                    if(grumpy[left] == 1){
                        curr -= customers[left];
                    }
                    left++;
                }

                res = Math.max(res, curr);
                right++;
            }

            return res;
        }
    }
}
