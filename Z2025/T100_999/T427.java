package Z2025.T100_999;

import java.util.*;

public class T427 {

// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;


    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}


    class Solution {
        public Node construct(int[][] grid) {
            return helper(grid, 0, 0, grid.length, grid[0].length);
        }

        // [up-left, down-right)
        private Node helper(int[][] grid, int up, int left, int down, int right){
            if(up + 1 == down){
                return new Node(grid[up][left] == 1, true, null, null, null, null);
            }

            Node upLeft = helper(grid, up, left, (up + down) / 2, (left + right) / 2);
            Node upRight = helper(grid, up, (left + right) / 2, (up + down) / 2, right);
            Node downLeft = helper(grid, (up + down) / 2, left, down, (left + right) / 2);
            Node downRight = helper(grid, (up + down) / 2, (left + right) / 2, down, right);

            if(upLeft.isLeaf && upRight.isLeaf && downLeft.isLeaf && downRight.isLeaf
                    && upLeft.val == upRight.val && upRight.val == downLeft.val && downLeft.val == downRight.val){
                return new Node(upLeft.val, true, null, null, null, null);
            }

            return new Node(upLeft.val, false, upLeft, upRight, downLeft, downRight);
        }
    }
}
