package Z2025.T100_999;

import java.util.*;

public class T426 {
    class Solution {
        Node head = null;
        Node prev = null;

        public Node treeToDoublyList(Node root) {
            if (root == null) {
                return null;
            }

            helper(root);

            // Connect the head and tail.
            head.left = prev;
            prev.right = head;

            return head;
        }

        private void helper(Node root) {
            if (root == null) {
                return;
            }

            helper(root.left);

            // Connect the previous node with the current node.
            if (prev == null) {
                head = root;
            } else {
                prev.right = root;
                root.left = prev;
            }

            // Update the previous node.
            prev = root;

            helper(root.right);
        }
    }

}
