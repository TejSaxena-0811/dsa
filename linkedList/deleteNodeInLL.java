package linkedList;



// delete node in a linked list in O(1) time.

// leetcode 237


// in this question, the head is not given to us, the node that is to be deleted is given. so if A is the node that is to be deleted, we copy val of B and paste it in A, then point A to next of B. this way we delete that node. this is not exactly deleting, as we are not deleting the reference, but without the head, it is impossible to delete a node, so this is a trick question.


// easy :)


// tc: O(1) , sc: O(1)
public class deleteNodeInLL {
    public static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
            this.next = null;
        }
    }
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}