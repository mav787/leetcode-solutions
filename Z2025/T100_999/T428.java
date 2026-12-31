package Z2025.T100_999;

import java.util.*;

public class T428 {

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


    class Codec {
        // Encodes a tree to a single string.
        public String serialize(Node root) {
            if(root == null){
                return "#";
            }

            StringBuilder sb = new StringBuilder();
            sb.append(root.val);

            if(root.children != null && root.children.size() != 0){
                sb.append("[");

                for(Node child : root.children){
                    sb.append(serialize(child)).append(",");
                }

                sb.setLength(sb.length() - 1);
                sb.append("]");
            }
            return sb.toString();
        }

        // Decodes your encoded data to tree.
        public Node deserialize(String data) {
            if(data.equals("#")){
                return null;
            }

            int i = 0;
            int val = 0;

            while(i < data.length() && data.charAt(i) >= '0' && data.charAt(i) <= '9'){
                val = val * 10 + data.charAt(i) - '0';
                i++;
            }

            Node root = new Node(val);
            root.children = new ArrayList<>();

            int start = i + 1;
            int depth = 0;
            while(i < data.length()){
                if(data.charAt(i) == '['){
                    depth++;
                }
                else if(data.charAt(i) == ']'){
                    depth--;
                }

                // Find the end of a direct child.
                if((data.charAt(i) == ',' && depth == 1) ||
                        (data.charAt(i) == ']' && depth == 0)){

                    String childString = data.substring(start, i);
                    root.children.add(deserialize(childString));

                    start = i + 1;
                }

                i++;
            }

            return root;

        }
    }

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.deserialize(codec.serialize(root));
}
