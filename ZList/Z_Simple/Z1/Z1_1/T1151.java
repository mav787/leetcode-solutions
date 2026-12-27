package ZList.Z_Simple.Z1.Z1_1;

import java.util.*;

public class T1151 {
    class Solution {
        public int minSwaps(int[] data) {
            int count = 0;
            int res = Integer.MAX_VALUE;
            for(int bit : data){
                if(bit == 1){
                    count++;
                }
            }

            int left = 0, right = 0;
            int curr = 0;

            while(right < data.length){
                if(data[right] == 1){
                    curr++;
                }

                if(right - left + 1 > count){
                    if(data[left] == 1){
                        curr--;
                    }
                    left++;
                }

                if(right - left + 1 == count){
                    res = Math.min(res, count - curr);
                }

                right++;
            }

            return res;
        }
    }

}
