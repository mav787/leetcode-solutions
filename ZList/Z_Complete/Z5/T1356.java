package ZList.Z_Complete.Z5;

import java.util.*;

public class T1356 {
    class Solution {
        public int[] sortByBits(int[] arr) {
            Integer[] arr2 = new Integer[arr.length];
            for(int i = 0; i < arr.length; i++){
                arr2[i] = arr[i];
            }
            Arrays.sort(arr2, (a, b) -> Integer.bitCount(a) == Integer.bitCount(b) ? a - b : Integer.bitCount(a) - Integer.bitCount(b));

            for(int i = 0; i < arr2.length; i++){
                arr[i] = arr2[i];
            }

            return arr;
        }
    }

}
