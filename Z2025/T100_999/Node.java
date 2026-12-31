package Z2025.T100_999;

public class Node {
	int val;

	Node left;

	Node right;

	Node() {}

	Node(int val) { this.val = val; }

      Node(int val, Node left, Node right) {

          this.val = val;

          this.left = left;

          this.right = right;

      }
}
