package Z2025.T100_999;

import java.util.*;

public class T430 {

// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};


    class Solution {
        public Node flatten(Node head) {
            if(head == null){
                return head;
            }

            if(head.child == null){
                head.next = flatten(head.next);
                if(head.next != null){
                    head.next.prev = head;
                }

                return head;
            }

            else{
                Node child = head.child;
                Node next = head.next;

                head.child = null;
                head.next = null;

                child = flatten(child);
                head.next = child;
                child.prev = head;

                while(child.next != null){
                    child = child.next;
                }

                child.next = next;
                if(next != null){
                    next.prev = child;
                }

                return head;
            }
        }
    }

}
