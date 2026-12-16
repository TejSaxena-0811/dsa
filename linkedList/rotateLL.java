package linkedList;


// leetcode 61




// optimized: (tc: O(n) , sc: O(1))
public class rotateLL {
    public static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
            this.next = null;
        }
    }
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null || k == 0){
            return head;
        }

        int len = 1;
        ListNode tail = head;
        while(tail.next != null){
            len++;
            tail = tail.next;
        }

        if(k % len == 0){
            return head;
        }

        k = k % len;

        tail.next = head;

        int noOfStepsToNewTail = len - k;
        ListNode newTail = head;
        while(newTail != null){
            noOfStepsToNewTail--;
            if(noOfStepsToNewTail == 0){
                break;
            }
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}
