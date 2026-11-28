package ZList.Z_Simple.Z1.Z1_1;

public class T2379 {
    class Solution {
        public int minimumRecolors(String blocks, int k) {
            int res = Integer.MAX_VALUE;

            int left = 0, right = 0;
            // [left, right]
            int whiteCount = 0;
            while(right < blocks.length()){
                if(blocks.charAt(right) == 'W'){
                    whiteCount++;
                }

                if(right - left + 1 > k){
                    if(blocks.charAt(left) == 'W'){
                        whiteCount--;
                    }
                    left++;
                }

                if(right - left + 1 == k){
                    res = Math.min(res, whiteCount);
                }

                right++;
            }

            return res;
        }
    }
}
