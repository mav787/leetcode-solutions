package ZList.Z_Simple.Z1.Z1_1;

public class T2090 {
    class Solution {
        public int[] getAverages(int[] nums, int k) {
            int n = nums.length;
            int[] res = new int[n];

            long sum = 0;
            int left = 0, right = 0;

            // [left, right] - [i - k, i + k]
            while(right < nums.length){
                sum += nums[right];

                if(right - left + 1 == k * 2 + 1){
                    int i = (left + right) / 2;
                    res[i] = (int)(sum / (2 * k + 1));

                    sum -= nums[left];
                    left++;
                }

                else{
                    res[right] = -1;
                }
                right++;
            }

            int i = (left + right) / 2;

            while(i < nums.length){
                res[i] = -1;
                i++;
            }

            return res;
        }
    }

}
