package Z2025.T100_999;

import java.util.*;

public class T421 {
    class Solution {
        public int findMaximumXOR(int[] nums) {
            int curr = 0;
            int mask = 0;

            // Determine the maximum XOR bit by bit, from high to low.
            for (int i = 30; i >= 0; i--) {

                // Extend the mask to include the current bit.
                mask |= (1 << i);

                // Calculate the prefix of each number and store it in the set.
                Set<Integer> set = new HashSet<>();
                for (int num : nums) {
                    set.add(num & mask);
                }

                // Preserve the previously determined bits in curr
                // and attempt to set the current bit to 1.
                int candidate = curr | (1 << i);

                // Check whether any two prefixes can produce candidate.
                // If a ^ b == candidate, then a ^ candidate == b.
                for (int prefix : set) {
                    if (set.contains(prefix ^ candidate)) {
                        curr = candidate;
                        break;
                    }
                }
            }

            return curr;
        }
    }
}
