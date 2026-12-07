package linkedList;




// detect a loop/cycle in a linked list

// leetcode 141






// brute force: (tc: O(n * logn) , sc: O(n)) ... tc is O(n) as every node of the LL is accessed, and hashmap operations take O(logn) time.
// can use hashset in place of hashmap too.
// import java.util.*;
// public class detectLoop {
//     public static class ListNode{
//         int val;
//         ListNode next;
//         ListNode(int val){
//             this.val = val;
//             this.next = null;
//         }
//     }
//     public boolean hasCycle(ListNode head) {
//         ListNode temp = head;
//         HashMap<ListNode , Integer> hash = new HashMap<>();
//         while(temp != null){
//             if(hash.containsKey(temp)){
//                 return true;
//             }
//             hash.put(temp , 1);
//             temp = temp.next;
//         }
//         return false;
//     }
// }











// optimized: (tc: O(n) , sc: O(1))
// tortoise-hare algorithm | slow and fast pointer algorithm
public class detectLoop {
    public static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
            this.next = null;
        }
    }
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){ // if the LL has a loop in it, then it will never reach null.
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }
        }
        return false;
    }
}