package Z2025.T100_999;

import java.util.*;

public class T431 {

// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};


    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     *     int val;
     *     TreeNode left;
     *     TreeNode right;
     *     TreeNode(int x) { val = x; }
     * }
     */

    class Codec {
        // Encodes an n-ary tree to a binary tree.
        public TreeNode encode(Node root) {
            if(root == null){
                return null;
            }

            TreeNode newRoot = new TreeNode(root.val);

            if(root.children != null && root.children.size() > 0){
                Node firstChild = root.children.get(0);
                TreeNode curr = encode(firstChild);
                newRoot.left = curr;

                for(int i = 1; i < root.children.size(); i++){
                    curr.right = encode(root.children.get(i));
                    curr = curr.right;
                }
            }

            return newRoot;
        }

        // Decodes your binary tree to an n-ary tree.
        public Node decode(TreeNode root) {
            if(root == null){
                return null;
            }

            Node newRoot = new Node(root.val, new ArrayList<>());
            if(root.left != null){
                TreeNode firstChild = root.left;
                newRoot.children.add(decode(firstChild));
                while(firstChild.right != null){
                    firstChild = firstChild.right;
                    newRoot.children.add(decode(firstChild));
                }
            }

            return newRoot;
        }
    }

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(root));
}
