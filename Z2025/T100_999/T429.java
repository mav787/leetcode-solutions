package Z2025.T100_999;

import java.util.*;

public class T429 {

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


    class Solution {
        public List<List<Integer>> levelOrder(Node root) {
            List<List<Integer>> res = new ArrayList<>();
            if(root == null){
                return res;
            }
            Queue<Node> queue = new LinkedList<>();
            queue.offer(root);

            while(!queue.isEmpty()){
                List<Integer> level = new ArrayList<>();
                int size = queue.size();
                for(int i = 0; i < size; i++){
                    Node node = queue.poll();
                    level.add(node.val);
                    for(Node child : node.children){
                        queue.offer(child);
                    }
                }
                res.add(level);
            }

            return res;
        }
    }
}
