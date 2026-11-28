package ZList.Z_Complete.Z5;

import java.util.*;

public class T3370 {
    class Solution {
        public int smallestNumber(int n) {
            int i = 1;
            while(i <= n){
                i <<= 1;
            }

            return i - 1;
        }
    }
}
