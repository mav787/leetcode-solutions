package ZList.Z_Complete.Z5;

import java.util.*;

public class T461 {
    class Solution {
        public int hammingDistance(int x, int y) {
            return Integer.bitCount(x ^ y);
        }
    }
}
