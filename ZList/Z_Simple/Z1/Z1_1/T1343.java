package ZList.Z_Simple.Z1.Z1_1;

public class T1343 {
    class Solution {
        public int numOfSubarrays(int[] arr, int k, int threshold) {
            if(arr.length < k){
                return 0;
            }

            long sum = (long)k * threshold;

            // [left, right]

            int left = 0, right = k - 1;
            int res = 0;

            long curr = 0;
            for(int i = 0; i < k; i++){
                curr += arr[i];
            }

            while(right < arr.length){
                if(curr >= sum){
                    res++;
                }

                right++;
                if(right < arr.length){
                    curr += arr[right];
                    curr -= arr[left];
                    left++;
                }
            }

            return res;

        }
    }
}
